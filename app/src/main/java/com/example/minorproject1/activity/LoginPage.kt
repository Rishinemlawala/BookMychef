package com.example.minorproject1.activity

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.ui.unit.TextUnit
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.minorproject1.R
import com.example.minorproject1.util.ConstantData

class LoginPage : AppCompatActivity() {

    private lateinit var NewUser:TextView;
    private lateinit var txtEmail:EditText;
    private lateinit var txtPassword:EditText;
    private lateinit var btnLogin:ImageView;

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login_page)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        NewUser = findViewById(R.id.NewUser);
        txtEmail = findViewById(R.id.txtEmail);
        txtPassword = findViewById(R.id.txtPassword);
        btnLogin = findViewById(R.id.btnLogin);




        NewUser.setOnClickListener({
            val i1 = Intent(this@LoginPage,SignUpPage::class.java)
            startActivity(i1)
        })


        btnLogin.setOnClickListener({
            val uname = txtEmail.text.toString()
            val pass = txtPassword.text.toString()


            if(!TextUtils.isEmpty(uname) && !TextUtils.isEmpty(pass)){
                val sp = getSharedPreferences(ConstantData.SP_NAME, MODE_PRIVATE)
                val ed = sp.edit();
                ed.putString(ConstantData.KEY_UNMAE,uname)
                ed.putString(ConstantData.KEY_PASS,pass)
                ed.commit()


            }else{
                Toast.makeText(this@LoginPage,
                    "Please Fill all Details", Toast.LENGTH_LONG).show()
            }







            if(uname.equals("admin") && pass.equals("admin")){
                val i2 = Intent(this@LoginPage,AdminActivity::class.java)
                startActivity(i2)
                finish()

            }else{
                val i3 = Intent(this@LoginPage,HomeActivity::class.java)
                startActivity(i3)
                finish()
            }

        })


    }
}