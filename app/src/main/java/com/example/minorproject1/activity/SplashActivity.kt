package com.example.minorproject1.activity

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.minorproject1.R

class SplashActivity : AppCompatActivity() {

    private lateinit var btnLogin:AppCompatButton;
    private lateinit var btnRegistration:AppCompatButton;

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splash)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnLogin = findViewById(R.id.btnLogin);
        btnRegistration = findViewById(R.id.btnRegistration);

        btnLogin.setOnClickListener({
            val I1 =Intent(this@SplashActivity,LoginPage::class.java)
            startActivity(I1)
        })

        btnRegistration.setOnClickListener({
            val I2 =Intent(this@SplashActivity,SignUpPage::class.java)
            startActivity(I2)
        })

    }
}
