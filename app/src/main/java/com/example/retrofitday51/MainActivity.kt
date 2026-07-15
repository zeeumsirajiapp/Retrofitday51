package com.example.retrofitday51

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.retrofitday51.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val toggle = ActionBarDrawerToggle(
            this,
            binding.drawerLayout,
            binding.toolbar,
            R.string.navigation_drawer_open,
            R.string.navigation_drawer_close
        )
        binding.drawerLayout.addDrawerListener(toggle)
        toggle.syncState()
        //bottom nav
        binding.bottomNav.setOnItemSelectedListener {

            when (it.itemId) {

                R.id.home -> {
                    replaceFragment(HomeFragment())
                    true
                }

                R.id.search -> {
                    replaceFragment(SearchFragment())
                    true
                }

                else -> false
            }
        }

        binding.bottomNav.selectedItemId = R.id.home

        //drawer
        binding.navigationView.setNavigationItemSelectedListener {

            when (it.itemId) {

                R.id.home -> {
                    binding.bottomNav.selectedItemId = R.id.home
                }

                R.id.search -> {
                    binding.bottomNav.selectedItemId = R.id.search
                }

                R.id.add -> {
                    Toast.makeText(this, "Add Clicked", Toast.LENGTH_SHORT).show()
                }

                R.id.fav -> {
                    Toast.makeText(this, "fav Clicked", Toast.LENGTH_SHORT).show()
                }

                R.id.logout -> {
                    Toast.makeText(this, "Logout Clicked", Toast.LENGTH_SHORT).show()
                }
            }

            binding.drawerLayout.closeDrawer(GravityCompat.START)
            true
        }


    }


    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.container, fragment)
            .commit()
    }

}