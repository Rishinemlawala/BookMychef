package com.example.minorproject1.activity.adapter

import android.annotation.SuppressLint
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.Base64
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.minorproject1.R
import com.example.minorproject1.activity.model.catmod
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.firebase.database.FirebaseDatabase
import com.orhanobut.dialogplus.DialogPlus
import com.orhanobut.dialogplus.OnItemClickListener
import com.orhanobut.dialogplus.ViewHolder


class CategoryAdapter(val categoryList: ArrayList<catmod>) : RecyclerView.Adapter<CategoryAdapter.Cartviewholder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): Cartviewholder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.row_cat, parent, false)
        return Cartviewholder(view)
    }

    override fun onBindViewHolder(holder: Cartviewholder, @SuppressLint("RecyclerView") position: Int) {
        val categorymodel = categoryList[position]
        holder.tvcat.text = categorymodel.cat_name
        Toast.makeText(holder.tvcat.context, categorymodel.cat_name, Toast.LENGTH_SHORT).show()

        val bitmap = base64ToBitmap(categorymodel.cat_pic ?: "")
        if (bitmap != null) {
            holder.img.setImageBitmap(bitmap)
        } else {
            holder.img.setImageResource(R.drawable.ic_launcher_foreground) // optional fallback
        }
        holder.btnedit.setOnClickListener {
            val dialog = DialogPlus.newDialog(holder.img.context)

                .setOnItemClickListener(object : OnItemClickListener {
                    public override fun onItemClick(
                        dialog: DialogPlus?,
                        item: Any?,
                        view: View?,
                        position: Int
                    ) {
                    }
                })
                .setExpanded(true)
                .setContentHolder(ViewHolder(R.layout.update_category))
                .create()
            dialog.show()
        }

        holder.btndel.setOnClickListener {
            val dialog = MaterialAlertDialogBuilder(holder.img.context)
            dialog.setTitle("Perment Delete")
            dialog.setMessage("Do you want to delete this category?")
            dialog.setPositiveButton("Yes"){_,_ ->
                val firebasedatabase = FirebaseDatabase.getInstance()
                val catref = firebasedatabase.getReference("Category")
                catref.child(categorymodel.id.toString()).removeValue()
                    .addOnSuccessListener {
                        Toast.makeText(holder.img.context, "Category Deleted Successfully", Toast.LENGTH_SHORT).show()
                        notifyDataSetChanged()
                        notifyItemRemoved(position)

                    }
                    .addOnFailureListener {
                        Toast.makeText(holder.img.context, "Failed to Delete Category", Toast.LENGTH_SHORT).show()
                    }

            }
            dialog.setNegativeButton("No"){_,_ ->

            }
            dialog.show()
        }
    }


    override fun getItemCount(): Int {
        return categoryList.size
    }


    class Cartviewholder(itemview: View) : RecyclerView.ViewHolder(itemview) {
        val img: ImageView = itemview.findViewById(R.id.img)
        val tvcat: TextView = itemview.findViewById(R.id.tvcat)
        val btnedit: Button = itemview.findViewById(R.id.btnedit)
        val btndel: Button = itemview.findViewById(R.id.btndel)

    }
    fun base64ToBitmap(base64Str: String): Bitmap? {
        return try {
            val decodedBytes = Base64.decode(base64Str, Base64.DEFAULT)
            BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.size)
        } catch (e: IllegalArgumentException) {
            e.printStackTrace()
            null
        }
    }
}