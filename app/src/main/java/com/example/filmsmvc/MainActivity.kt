package com.example.filmsmvc

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.filmsmvc.databinding.ActivityMainBinding
import com.example.filmsmvc.ui.FavoritesFragment
import com.example.filmsmvc.ui.SearchFragment
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //настройка бокового меню
        binding.navigationView.setNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_search -> {
                    loadFragment(SearchFragment())
                    binding.drawerLayout.closeDrawers()
                    true
                }
                R.id.nav_favorites -> {
                    loadFragment(FavoritesFragment())
                    binding.drawerLayout.closeDrawers()
                    true
                }
                else -> false
            }
        }

        //загружаем первый экран при старте
        if (savedInstanceState == null) {
            loadFragment(SearchFragment())
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}