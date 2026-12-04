package com.example.firstsubmissionexpert.presentation.detail.view

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.net.toUri
import androidx.core.text.HtmlCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.bumptech.glide.Glide
import com.example.firstsubmissionexpert.R
import com.example.firstsubmissionexpert.databinding.ActivityDetailBinding
import com.example.firstsubmissionexpert.domain.entity.detail.DetailEventDataEntity
import com.example.firstsubmissionexpert.presentation.detail.viewmodel.DetailViewmodel
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel
import org.koin.core.parameter.parametersOf

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    private val eventId: Int by lazy {
        intent.getIntExtra(EXTRA_EVENT_ID, -1)
    }

    private val viewModel: DetailViewmodel by viewModel { parametersOf(eventId) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        observeViewModel()
    }

    private fun observeViewModel() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.detailEventState.collect { state ->
                    binding.progressBar.visibility = if (state.isLoading) View.VISIBLE else View.GONE

                    if (state.isError) {
                        binding.tvErrorMessage.visibility = View.VISIBLE
                        binding.tvErrorMessage.text = state.message
                        binding.svContent.visibility = View.GONE
                    } else {
                        binding.tvErrorMessage.visibility = View.GONE
                        if (state.data != null) {
                            binding.svContent.visibility = View.VISIBLE
                            bindDetailData(state.data)
                        } else if (!state.isLoading) {
                            binding.tvErrorMessage.visibility = View.VISIBLE
                            binding.tvErrorMessage.text = state.message.ifEmpty { "Data tidak ditemukan" }
                            binding.svContent.visibility = View.GONE
                        }
                    }
                }
            }
        }
    }

    private fun bindDetailData(data: DetailEventDataEntity) {
        binding.apply {
            val imageUrl = if (!data.mediaCover.isNullOrEmpty()) data.mediaCover else data.imageLogo
            Glide.with(this@DetailActivity)
                .load(imageUrl)
                .into(ivEventMediaCover)

            tvEventName.text = data.name.orEmpty()
            tvEventCategory.text = data.category.orEmpty()
            tvEventOwner.text = getString(R.string.event_owner, data.ownerName.orEmpty())
            tvEventCity.text = getString(R.string.event_city, data.cityName.orEmpty())
            tvEventTime.text = getString(R.string.event_time, data.beginTime.orEmpty(), data.endTime.orEmpty())

            val remainingQuota = (data.quota ?: 0) - (data.registrants ?: 0)
            tvEventQuota.text = getString(R.string.event_quota, remainingQuota)

            tvEventSummary.text = data.summary.orEmpty()
            tvEventDescription.text = HtmlCompat.fromHtml(
                data.description.orEmpty(),
                HtmlCompat.FROM_HTML_MODE_COMPACT
            )

            btnOpenLink.setOnClickListener {
                data.link?.let { url ->
                    if (url.isNotEmpty()) {
                        val intent = Intent(Intent.ACTION_VIEW, url.toUri())
                        startActivity(intent)
                    }
                }
            }
        }
    }

    companion object {
        const val EXTRA_EVENT_ID = "extra_event_id"

        fun start(context: Context, eventId: Int) {
            val intent = Intent(context, DetailActivity::class.java).apply {
                putExtra(EXTRA_EVENT_ID, eventId)
            }
            context.startActivity(intent)
        }
    }
}