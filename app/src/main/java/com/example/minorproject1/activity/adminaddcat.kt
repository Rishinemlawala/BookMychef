package com.example.minorproject1.activity

import android.app.Activity
import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.provider.MediaStore
import android.util.Base64
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.minorproject1.R
import com.example.minorproject1.activity.model.catmod
import com.github.dhaval2404.imagepicker.ImagePicker
import com.google.firebase.database.FirebaseDatabase
import de.hdodenhof.circleimageview.CircleImageView
import java.io.ByteArrayOutputStream

class adminaddcat : AppCompatActivity() {
    private lateinit var ed: EditText
    private lateinit var chbtn: Button
    private lateinit var buttonAdd: Button
    private lateinit var cirimg: CircleImageView
    var bitmap: Bitmap? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_adminaddcat)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        ed=findViewById(R.id.editTextCategory)
        chbtn=findViewById(R.id.imgbtn)
        buttonAdd=findViewById(R.id.buttonAdd)
        cirimg=findViewById(R.id.cirimg)

        buttonAdd.setOnClickListener {
            val catname = ed.text.toString()
            val catpic = imageToBase64(bitmap!!)
            if (catname.isEmpty()) {
                Toast.makeText(this, "Please Enter Category Name", Toast.LENGTH_SHORT).show()
            } else if(catpic.isEmpty()){
                Toast.makeText(this, "Please Select Image", Toast.LENGTH_SHORT).show()
            } else {
                val firebasedatabase = FirebaseDatabase.getInstance()
                val catref = firebasedatabase.getReference("Category")
                val catid = catref.push().key
                val categorymodel = catmod(catid,catname, catpic)

                catid.let {
                    catref.child(it!!).setValue(categorymodel)
                        .addOnFailureListener {
                            Toast.makeText(this, "Failed to Add Category", Toast.LENGTH_SHORT)
                                .show()
                        }.addOnSuccessListener {
                            Toast.makeText(this, "Category Added Successfully", Toast.LENGTH_SHORT)
                                .show()
                            finish()
                        }
                }

            }
        }

        chbtn.setOnClickListener {
            ImagePicker.with(this)
                .crop()                    //Crop image(Optional), Check Customization for more option
                .compress(1024)            //Final image size will be less than 1 MB(Optional)
                .maxResultSize(
                    1080,
                    1080
                )    //Final image resolution will be less than 1080 x 1080(Optional)
                .start()
        }

    }
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if(resultCode== Activity.RESULT_OK){
            val uri = data!!.data
            cirimg.setImageURI(data?.data)

            try {
                bitmap= MediaStore.Images.Media.getBitmap(contentResolver, uri)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }else{
            //toast
        }

    }
    fun imageToBase64(bitmap: Bitmap): String {
        val outputStream = ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStream)
        val byteArray = outputStream.toByteArray()
        return Base64.encodeToString(byteArray, Base64.DEFAULT)
    }
}