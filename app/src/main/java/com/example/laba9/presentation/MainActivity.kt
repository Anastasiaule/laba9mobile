package com.example.laba9.presentation

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.laba9.R
import com.example.laba9.databinding.ActivityMainBinding
import com.example.laba9.presentation.fragments.*
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupBottomNavigation()

        if (savedInstanceState == null) {
            loadFragment(BattleFragment())
        }
    }

    private fun setupBottomNavigation() {
        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_battle -> {
                    loadFragment(BattleFragment())
                    true
                }
                R.id.nav_monsters -> {
                    loadFragment(MonsterLibraryFragment())
                    true
                }
                R.id.nav_recycler -> {
                    loadFragment(ParticipantRecyclerFragment())
                    true
                }
                R.id.nav_data_management -> {
                    loadFragment(DataManagementFragment())
                    true
                }
                R.id.nav_network -> {
                    loadFragment(NetworkMonsterFragment())
                    true
                }
                else -> false
            }
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}