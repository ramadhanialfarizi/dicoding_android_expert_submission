package com.example.firstsubmissionexpert.presentation.home.view

import android.content.Context
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.example.firstsubmissionexpert.R
import com.example.firstsubmissionexpert.databinding.ActivityMainBinding
import com.example.firstsubmissionexpert.presentation.detail.view.DetailActivity
import com.google.android.play.core.splitcompat.SplitCompat

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun attachBaseContext(newBase: Context) {
        super.attachBaseContext(newBase)
        SplitCompat.installActivity(this)
    }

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

        setupNavigation()
    }

    /**
     * Menghubungkan BottomNavigationView dengan Jetpack Navigation Component (DynamicNavHostFragment).
     *
     * Catatan terkait Dynamic Feature Module (:favorite):
     * - Proses pengecekan, download on-demand, konfirmasi Play Store, dan instalasi modul :favorite
     *   yang sebelumnya ditangani manual lewat SplitInstallManager & SplitInstallStateUpdatedListener
     *   kini ditangani secara otomatis oleh DynamicNavHostFragment (activity_main.xml) bersama atribut
     *   app:moduleName="favorite" pada destinasi favoriteEventFragment di main_navigation.xml.
     *
     * - SplitCompat.installActivity(this) di attachBaseContext() tetap dipertahankan agar resource
     *   dan class dari modul :favorite langsung dapat diakses setelah selesai terpasang.
     *
     * - Jika ke depannya butuh UI/Toast custom selama proses download, gunakan DynamicInstallMonitor
     *   + DynamicExtras atau custom AbstractProgressFragment via app:progressDestination.
     */
    private fun setupNavigation() {
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.fragment_container) as NavHostFragment
        val navController = navHostFragment.navController
        binding.bottomNav.setupWithNavController(navController)
    }

    fun navigateToDetail(eventId: Int) {
        DetailActivity.start(this, eventId)
    }
}
