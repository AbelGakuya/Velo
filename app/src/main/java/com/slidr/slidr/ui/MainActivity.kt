package com.slidr.stridr.ui

import android.content.Intent
import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import androidx.core.content.ContextCompat
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.ui.setupWithNavController
import com.slidr.stridr.R



import com.slidr.slidr.other.Constants.ACTION_SHOW_TRACKING_FRAGMENT
//import com.amg.run.ui.fragments.AppDisclosureDialog
import com.slidr.stridr.databinding.ActivityMainBinding
//import com.example.run.databinding.ActivityMainBinding
//import com.example.run.other.Constants.ACTION_SHOW_TRACKING_FRAGMENT
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set toolbar as ActionBar
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        // Make the Up button (back arrow) white
        supportActionBar?.setHomeAsUpIndicator(
            ContextCompat.getDrawable(this, R.drawable.ic_arrow_back_white)
        )

        // Initialize NavController
        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.navHostFragment) as NavHostFragment
        val navController = navHostFragment.navController

        // Show Up button only on SettingsFragment
        navController.addOnDestinationChangedListener { _, destination, _ ->
            supportActionBar?.setDisplayHomeAsUpEnabled(destination.id == R.id.settingsFragment)
        }

        // Handle Up button press
        binding.toolbar.setNavigationOnClickListener {
            navController.navigateUp()
        }

        // Set default toolbar title
        binding.toolbarTitle.text = "Velo"

        // Navigate via intent if needed
        navigateToTrackingFragmentIfNeeded(intent)

        // Navigation bar styling for Android O+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            window.navigationBarColor = ContextCompat.getColor(this, R.color.surfaceColor)
            window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR
        }
    }




    override fun onNewIntent(intent: Intent?) {
        super.onNewIntent(intent)
        navigateToTrackingFragmentIfNeeded(intent)
    }
//
//    private fun showAppDisclosureDialog(){
//       val dialog = MaterialAlertDialogBuilder(this, R.style.AlertDialogTheme)
//           .setTitle("App Disclosure")
//            .setMessage("RUN collects location data using Google Maps to enable access to current location updates requests even when the app is closed or not in use, for subsequent calculation of your total distance covered.")
//            .setIcon(R.drawable.ic_run)
//            .setPositiveButton("Ok"){_,_ ->
//                yesListener?.let {yes ->
//                    yes()
//                }
//            }
////            .setNegativeButton("Deny"){ dialogInterface,_ ->
////                dialogInterface.cancel()
////            }
//            .create()
//    }

    private fun navigateToTrackingFragmentIfNeeded(intent: Intent?){
        val navHostFragment = supportFragmentManager.findFragmentById(R.id.navHostFragment) as NavHostFragment
        if (intent?.action == ACTION_SHOW_TRACKING_FRAGMENT){
            navHostFragment.findNavController().navigate(R.id.action_global_trackingFragment)
        }
    }
}