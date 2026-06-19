package com.example.admin_dish_dash

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.admin_dish_dash.adapter.DeliveryAdapter
import com.example.admin_dish_dash.databinding.ActivityOutForDeliveryBinding

class OutForDeliveryActivity : AppCompatActivity() {

    private val binding : ActivityOutForDeliveryBinding by lazy {
        ActivityOutForDeliveryBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        val cutosmerName = arrayListOf("Deepanshu","Anchal" , "Dev" , "Manya Gupta")
        val moneyStatus = arrayListOf("received" , "not received" , "received" , "pending")
        val adapter = DeliveryAdapter(cutosmerName , moneyStatus)
        binding.deliveryRecyclerView.adapter = adapter
        binding.deliveryRecyclerView.layoutManager = LinearLayoutManager(this)

        binding.backButton.setOnClickListener {
            finish()
        }

    }
}