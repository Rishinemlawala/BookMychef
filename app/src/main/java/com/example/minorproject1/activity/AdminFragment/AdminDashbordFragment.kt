package com.example.minorproject1.activity.AdminFragment

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.denzcoskun.imageslider.ImageSlider
import com.example.minorproject1.R
import com.example.minorproject1.activity.adminshowcat
import com.google.android.material.card.MaterialCardView


class AdminDashbordFragment : Fragment() {
    private lateinit var cat: MaterialCardView
    private lateinit var view: View
    private lateinit var image_slider:ImageSlider;

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Inflate the layout for this fragment
        view= inflater.inflate(R.layout.fragment_admin_dashbord, container, false)
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        cat=view.findViewById(R.id.cat)
        cat.setOnClickListener {
            val intent = Intent(context, adminshowcat::class.java)
            startActivity(intent)
        }
    }

}