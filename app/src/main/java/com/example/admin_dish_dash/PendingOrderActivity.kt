package com.example.admin_dish_dash

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.admin_dish_dash.adapter.DeliveryAdapter
import com.example.admin_dish_dash.adapter.PendingOrderAdapter
import com.example.admin_dish_dash.databinding.ActivityPendingOrderBinding

class PendingOrderActivity : AppCompatActivity() {
    private val binding: ActivityPendingOrderBinding by lazy {
        ActivityPendingOrderBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        val orderedCustomerName =
            arrayListOf("Deepanshu", "Anchal", "Dev", "Manya Gupta")
        val orderQuantity = arrayListOf("8", "6", "5", "10")
        val orderFoodImage = arrayListOf(
            R.drawable.menu_photo,
            R.drawable.menu_photo_2,
            R.drawable.menuphoto3,
            R.drawable.menu_photo
        )
        val adapter = PendingOrderAdapter(orderedCustomerName, orderQuantity , orderFoodImage , this)
        binding.pendingOrderRecyclerView.adapter = adapter
        binding.pendingOrderRecyclerView.layoutManager = LinearLayoutManager(this)

        binding.backButton.setOnClickListener {
            finish()
        }

    }
}