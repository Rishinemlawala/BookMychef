package com.example.minorproject1.activity

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.minorproject1.R
import com.example.minorproject1.activity.adapter.CategoryAdapter
import com.example.minorproject1.activity.model.catmod
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class adminshowcat : AppCompatActivity() {
    private lateinit var fbtn: FloatingActionButton
    private lateinit var recyclerView: RecyclerView
    val categorylist : ArrayList<catmod> = ArrayList<catmod>()
    var adapter: CategoryAdapter? =null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_adminshowcat)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        fbtn=findViewById(R.id.fbtn);
        recyclerView=findViewById(R.id.recycler);

        fbtn.setOnClickListener {
            val intent = Intent(this, adminaddcat::class.java)
            startActivity(intent)
        }

        adapter=CategoryAdapter(categorylist)
        recyclerView.layoutManager= LinearLayoutManager(this)
        recyclerView.adapter=adapter
        fetchcat()
    }
    fun fetchcat() {
        val firebasedatabase = FirebaseDatabase.getInstance()
        val catref = firebasedatabase.getReference("Category")

        catref.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                try {
                    categorylist.clear()  // Clear existing list
                    for (catSnap in snapshot.children) {
                        val cat = catSnap.getValue(catmod::class.java)
                        if (cat != null) {
                            categorylist.add(cat)
                        }
                    }
                    adapter?.notifyDataSetChanged()
                } catch (e: Exception) {
                    Toast.makeText(this@adminshowcat, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@adminshowcat, "Failed to fetch data", Toast.LENGTH_SHORT).show()
            }
        })
    }

}