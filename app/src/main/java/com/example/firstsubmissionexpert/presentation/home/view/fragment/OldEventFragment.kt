package com.example.firstsubmissionexpert.presentation.home.view.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.firstsubmissionexpert.databinding.FragmentOldEventBinding
import com.example.firstsubmissionexpert.presentation.home.view.MainActivity
import com.example.firstsubmissionexpert.presentation.home.view.adapter.EventAdapter
import com.example.firstsubmissionexpert.presentation.home.viewmodel.OldEventViewmodel
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel

class OldEventFragment : Fragment() {

    private var _binding: FragmentOldEventBinding? = null
    private val binding get() = _binding!!

    private val viewModel: OldEventViewmodel by viewModel()
    private lateinit var eventAdapter: EventAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOldEventBinding.inflate(inflater, container, false)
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
                viewModel.listEventState.collect { state ->
                    binding.progressBar.visibility = if (state.isLoading) View.VISIBLE else View.GONE

                    if (state.isError || state.listEvents.isNullOrEmpty()) {
                        binding.tvMessage.visibility = View.VISIBLE
                        binding.tvMessage.text = state.message
                        binding.rvEvents.visibility = View.GONE
                    } else {
                        binding.tvMessage.visibility = View.GONE
                        binding.rvEvents.visibility = View.VISIBLE
                        eventAdapter.submitList(state.listEvents.filterNotNull())
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}