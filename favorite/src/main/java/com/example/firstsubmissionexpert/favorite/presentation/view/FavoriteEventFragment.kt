package com.example.firstsubmissionexpert.favorite.presentation.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.firstsubmissionexpert.favorite.databinding.FragmentFavoriteEventBinding
import com.example.firstsubmissionexpert.favorite.presentation.viewmodel.FavoriteEventViewmodel
import com.example.firstsubmissionexpert.favorite.utils.di.favoriteModule
import com.example.firstsubmissionexpert.presentation.home.view.MainActivity
import com.example.firstsubmissionexpert.presentation.home.view.adapter.EventAdapter
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel
import org.koin.core.context.loadKoinModules

class FavoriteEventFragment : Fragment() {

    private var _binding: FragmentFavoriteEventBinding? = null
    private val binding get() = _binding!!

    private val viewModel: FavoriteEventViewmodel by viewModel()
    private lateinit var eventAdapter: EventAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        loadFavoriteModuleOnce
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFavoriteEventBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        eventAdapter = EventAdapter().apply {
            onItemClick = { event ->
                event.id?.let { eventId ->
                    (activity as? MainActivity)?.navigateToDetail(eventId)
                }
            }
        }
        binding.rvEvents.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = eventAdapter
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.favoriteEventState.collect { state ->
                    binding.progressBar.visibility = if (state.isLoading) View.VISIBLE else View.GONE

                    if (state.isError || state.data.isNullOrEmpty()) {
                        binding.tvMessage.visibility = View.VISIBLE
                        binding.tvMessage.text = state.message.ifEmpty { "You have no favorites yet" }
                        binding.rvEvents.visibility = View.GONE
                    } else {
                        binding.tvMessage.visibility = View.GONE
                        binding.rvEvents.visibility = View.VISIBLE
                        eventAdapter.submitList(state.data)
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private val loadFavoriteModuleOnce by lazy {
            loadKoinModules(favoriteModule)
        }
    }
}
