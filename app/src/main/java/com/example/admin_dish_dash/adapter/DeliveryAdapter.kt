package com.example.admin_dish_dash.adapter

import android.content.res.ColorStateList
import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.admin_dish_dash.databinding.ActivitySignUpBinding
import com.example.admin_dish_dash.databinding.DeliveryItemBinding

class DeliveryAdapter(
    private val customerNames: ArrayList<String>,
    private val moneyStatus: ArrayList<String>,
) :
    RecyclerView.Adapter<DeliveryAdapter.DeliveryViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DeliveryViewHolder {
        val binding =
            DeliveryItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return DeliveryViewHolder(binding)
    }


    override fun onBindViewHolder(holder: DeliveryViewHolder, position: Int) {
        holder.bind(position)
    }

    override fun getItemCount(): Int = customerNames.size

    inner class DeliveryViewHolder(private val binding: DeliveryItemBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(position: Int) {
            binding.apply {
                customerName.text = customerNames[position]
                statusMoney.text = moneyStatus[position]


                //color change krne k liye color map use hoota h
                val colorMap = mapOf(
                    "received" to Color.GREEN,
                    "not received" to Color.RED,
                    "pending" to Color.GRAY
                )
                //Text ka color change krne k liye yee method use hoota h
                statusMoney.setTextColor(colorMap[moneyStatus[position]] ?: Color.BLACK)

                //yee hme cardview ka color change krne k liye bakcground color change krna hoota h
                statusCardview.backgroundTintList =
                    ColorStateList.valueOf(colorMap[moneyStatus[position]] ?: Color.BLACK)

            }
        }
    }


}