package com.example.firstsubmissionexpert.presentation.home.view

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.firstsubmissionexpert.R
import com.example.firstsubmissionexpert.databinding.ActivityMainBinding
import com.example.firstsubmissionexpert.presentation.detail.view.DetailActivity
import com.example.firstsubmissionexpert.presentation.home.view.fragment.LatestEventFragment
import com.example.firstsubmissionexpert.presentation.home.view.fragment.OldEventFragment
import com.example.firstsubmissionexpert.presentation.home.view.fragment.SettingsFragment
import com.google.android.play.core.splitcompat.SplitCompat
import com.google.android.play.core.splitinstall.SplitInstallManager
import com.google.android.play.core.splitinstall.SplitInstallManagerFactory
import com.google.android.play.core.splitinstall.SplitInstallRequest
import com.google.android.play.core.splitinstall.SplitInstallStateUpdatedListener
import com.google.android.play.core.splitinstall.model.SplitInstallSessionStatus

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var splitInstallManager: SplitInstallManager
    private var favoriteInstallSessionId: Int = 0

    private val confirmationLauncher = registerForActivityResult(
        ActivityResultContracts.StartIntentSenderForResult()
    ) { result ->
        if (result.resultCode != RESULT_OK) {
            Toast.makeText(this, "Installation cancelled", Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * Listener untuk memantau status download dan instalasi dynamic module (:favorite) secara asynchronous.
     * startInstall().addOnSuccessListener hanya menandakan permintaan download berhasil diterima (bukan selesai),
     * sehingga listener ini dibutuhkan untuk:
     * - REQUIRES_USER_CONFIRMATION: menampilkan dialog konfirmasi Play Store jika ukuran modul besar.
     * - INSTALLED: memastikan modul benar-benar sudah terpasang sebelum mengaktifkan SplitCompat dan membuka FavoriteEventFragment.
     * - FAILED: menangani kegagalan yang terjadi di tengah proses download/instalasi.
     */
    private val splitInstallListener = SplitInstallStateUpdatedListener { state ->
        if (state.sessionId() != favoriteInstallSessionId) return@SplitInstallStateUpdatedListener
        when (state.status()) {
            SplitInstallSessionStatus.REQUIRES_USER_CONFIRMATION -> {
                splitInstallManager.startConfirmationDialogForResult(state, confirmationLauncher)
            }
            SplitInstallSessionStatus.INSTALLED -> {
                SplitCompat.installActivity(this)
                Toast.makeText(this, "Success installing favorite module", Toast.LENGTH_SHORT).show()
                if (!isFinishing && !isDestroyed && !supportFragmentManager.isStateSaved) {
                    if (openFavoriteFragment()) {
                        binding.bottomNav.menu.findItem(R.id.favoriteEventFragment)?.isChecked = true
                    }
                }
            }
            SplitInstallSessionStatus.FAILED -> {
                Log.e(TAG, "Failed installing favorite module, errorCode=${state.errorCode()}")
                Toast.makeText(this, "Error installing favorite module", Toast.LENGTH_SHORT).show()
            }
            else -> Unit
        }
    }

    override fun attachBaseContext(newBase: Context) {
        super.attachBaseContext(newBase)
        SplitCompat.installActivity(this)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        splitInstallManager = SplitInstallManagerFactory.create(this)
        splitInstallManager.registerListener(splitInstallListener)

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
                R.id.favoriteEventFragment -> {
                    installFavoriteModule()
                }
                R.id.settingsFragment -> {
                    loadFragment(SettingsFragment())
                    true
                }
                else -> false
            }
        }
    }

    override fun onDestroy() {
        splitInstallManager.unregisterListener(splitInstallListener)
        super.onDestroy()
    }

    fun navigateToDetail(eventId: Int) {
        DetailActivity.start(this, eventId)
    }

    private fun installFavoriteModule(): Boolean {
        if (splitInstallManager.installedModules.contains(MODULE_FAVORITE)) {
            return openFavoriteFragment()
        } else {
            val request = SplitInstallRequest.newBuilder()
                .addModule(MODULE_FAVORITE)
                .build()

            splitInstallManager.startInstall(request)
                .addOnSuccessListener { sessionId ->
                    favoriteInstallSessionId = sessionId
                    Toast.makeText(this, "Installing favorite module...", Toast.LENGTH_SHORT).show()
                }
                .addOnFailureListener { e ->
                    Log.e(TAG, "Error requesting favorite module install", e)
                    Toast.makeText(this, "Error installing favorite module", Toast.LENGTH_SHORT).show()
                }
            return false
        }
    }

    private fun openFavoriteFragment(showError: Boolean = true): Boolean {
        val fragment = instantiateFavoriteFragment()
        return if (fragment != null) {
            loadFragment(fragment)
            true
        } else {
            if (showError) {
                Toast.makeText(
                    this,
                    "Favorite feature is not available",
                    Toast.LENGTH_SHORT
                ).show()
            }
            false
        }
    }

    private fun instantiateFavoriteFragment(): Fragment? {
        return try {
            supportFragmentManager.fragmentFactory.instantiate(
                classLoader,
                FAVORITE_FRAGMENT_CLASS
            )
        } catch (e: Exception) {
            Log.e(TAG, "Failed to load FavoriteEventFragment", e)
            null
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }

    companion object {
        private const val TAG = "MainActivity"
        private const val MODULE_FAVORITE = "favorite"
        private const val FAVORITE_FRAGMENT_CLASS =
            "com.example.firstsubmissionexpert.favorite.presentation.view.FavoriteEventFragment"
    }
}