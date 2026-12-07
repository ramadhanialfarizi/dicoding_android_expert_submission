package com.example.firstsubmissionexpert.presentation.home.view.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.firstsubmissionexpert.R
import com.example.firstsubmissionexpert.databinding.FragmentSettingsBinding
import com.example.firstsubmissionexpert.presentation.home.viewmodel.SettingsViewmodel
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel

class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: SettingsViewmodel by viewModel()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupListeners()
        observeViewModel()
    }

    private fun setupListeners() {
        binding.cardDarkMode.setOnClickListener {
            binding.switchTheme.toggle()
        }

        binding.switchTheme.setOnCheckedChangeListener { _, isChecked ->
            if (viewModel.isDark.value != isChecked) {
                viewModel.setTheme(isChecked)
            }
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.isDark.collect { isDark ->
                    if (binding.switchTheme.isChecked != isDark) {
                        binding.switchTheme.isChecked = isDark
                    }
                    binding.tvDarkModeDesc.setText(
                        if (isDark) R.string.dark_mode_enabled else R.string.light_mode_enabled,
                    )
                    applyTheme(isDark)
                }
            }
        }
    }

    private fun applyTheme(isDark: Boolean) {
        val targetMode = if (isDark) {
            AppCompatDelegate.MODE_NIGHT_YES
        } else {
            AppCompatDelegate.MODE_NIGHT_NO
        }
        if (AppCompatDelegate.getDefaultNightMode() != targetMode) {
            AppCompatDelegate.setDefaultNightMode(targetMode)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
