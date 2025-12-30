package com.example.minorproject1.activity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.minorproject1.R
import com.example.minorproject1.activity.AdminFragment.AdminDashbordFragment
import com.example.minorproject1.activity.AdminFragment.AdminReportFragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class AdminActivity : AppCompatActivity() {

    private lateinit var bnvAdmin: BottomNavigationView
    private lateinit var toolbarAdmin: Toolbar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_admin)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0)
            insets
        }


        bnvAdmin = findViewById(R.id.bnvAdmin);
        toolbarAdmin = findViewById(R.id.toolbarAdmin);

        val fragment = AdminDashbordFragment()
        addFragment(fragment)
        bnvAdmin.setOnNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.dashboardAdmin -> {
                    val fragment = AdminDashbordFragment()
                    addFragment(fragment)
                    true
                }
                R.id.reposrtsAdmin -> {
                    val fragment = AdminReportFragment()
                    addFragment(fragment)
                    true
                }
                else -> false
            }
        }


    }

    fun addFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .add(R.id.frame, fragment)
            .commit()
    }

    fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.frame, fragment)
            .commit()
    }

}