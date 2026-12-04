package com.example.firstsubmissionexpert.presentation.home.view

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.firstsubmissionexpert.R
import com.example.firstsubmissionexpert.databinding.ActivityMainBinding
import com.example.firstsubmissionexpert.presentation.detail.view.DetailActivity
import com.example.firstsubmissionexpert.presentation.home.view.fragment.LatestEventFragment
import com.example.firstsubmissionexpert.presentation.home.view.fragment.OldEventFragment

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        if (savedInstanceState == null) {
            loadFragment(LatestEventFragment())
            binding.bottomNav.selectedItemId = R.id.latestEventFragment
        }

        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.latestEventFragment -> {
                    loadFragment(LatestEventFragment())
                    true
                }
                R.id.oldEventFragment -> {
                    loadFragment(OldEventFragment())
                    true
                }
                else -> false
            }
        }
    }

    fun navigateToDetail(eventId: Int) {
        DetailActivity.start(this, eventId)
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}