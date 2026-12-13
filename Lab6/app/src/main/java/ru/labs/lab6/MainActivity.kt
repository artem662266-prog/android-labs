package ru.labs.lab6

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.fragment.app.FragmentActivity
import androidx.navigation.fragment.NavHostFragment

class MainActivity : FragmentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        if (savedInstanceState == null) {
            val host = NavHostFragment.create(R.navigation.pokedex)
            supportFragmentManager.beginTransaction()
                .replace(R.id.host, host)
                .setPrimaryNavigationFragment(host)
                .commit()
        }
    }
}
