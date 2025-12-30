package com.example.minorproject1.activity

import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.minorproject1.R
import com.example.minorproject1.activity.model.Usermodel
import com.google.firebase.database.FirebaseDatabase

class SignUpPage : AppCompatActivity() {
    private lateinit var name: EditText;
    private lateinit var email:EditText;
    private lateinit var password:EditText;
    private lateinit var mob:EditText;
    private lateinit var imageView4:ImageView;
   private lateinit var AlreadyAccount:TextView;

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_up_page)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        name = findViewById(R.id.txtName);
        email = findViewById(R.id.txtEmail);
        password = findViewById(R.id.txtPassword);
        mob = findViewById(R.id.mob1);
        imageView4 = findViewById(R.id.imageView4);

        val name = name.text.toString();
        val email = email.text.toString();
        val password = password.text.toString();
        val mob = mob.text.toString();

        imageView4.setOnClickListener({
//            if (TextUtils.isEmpty(name)) {
//                Toast.makeText(this@SignUpPage, "Enter Name", Toast.LENGTH_SHORT).show()
//            } else if (TextUtils.isEmpty(email)) {
//                Toast.makeText(this@SignUpPage, "Enter Email", Toast.LENGTH_SHORT).show()
//            } else if (TextUtils.isEmpty(password)) {
//                Toast.makeText(this@SignUpPage, "Enter Password", Toast.LENGTH_SHORT).show()
//            } else if (TextUtils.isEmpty(mob)) {
//                Toast.makeText(this@SignUpPage, "Enter Mobile Number", Toast.LENGTH_SHORT).show()
//            }else{
                val database=FirebaseDatabase.getInstance()
                val useref=database.getReference("Users")
                val user=Usermodel(name,email,password,mob)
                val userid=useref.push().key
            userid.let {
                useref.child(it!!).setValue(user)
                    .addOnFailureListener {
                        Toast.makeText(this, "Not Registered", Toast.LENGTH_SHORT).show()
                    }
                    .addOnSuccessListener {
                        val i1 = Intent(this@SignUpPage,LoginPage::class.java)
                        startActivity(i1)
                    }
            }



        })



        AlreadyAccount = findViewById(R.id.AlreadyAccount);

        AlreadyAccount.setOnClickListener({
            val i1 = Intent(this@SignUpPage,LoginPage::class.java)
            startActivity(i1)
        })
    }
}