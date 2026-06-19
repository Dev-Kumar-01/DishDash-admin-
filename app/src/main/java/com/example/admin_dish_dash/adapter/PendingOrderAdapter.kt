package com.example.admin_dish_dash.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.admin_dish_dash.databinding.PendingorderItemBinding

class PendingOrderAdapter(
    private val customerName: ArrayList<String>,
    private val quatity: ArrayList<String>,
    private val foodImage: ArrayList<Int> ,
    private val context: Context
) : RecyclerView.Adapter<PendingOrderAdapter.PendingOrderViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PendingOrderViewHolder {
        val binding = PendingorderItemBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return PendingOrderViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PendingOrderViewHolder, position: Int) {
        holder.bind(position)
    }

    override fun getItemCount(): Int = customerName.size

    inner class PendingOrderViewHolder(private val binding: PendingorderItemBinding) :
        RecyclerView.ViewHolder(binding.root) {
        private var isAccepted = false
        fun bind(position: Int) {
            binding.apply {

                customerNamePO.text = customerName[position]
                quantityPO.text = quatity[position]
                foodImageView.setImageResource(foodImage[position])

                //Accept button ko click krne pr rtext change ho jaaye
                orderAcceptBtn.apply{
                    //Yeee bss text change krne k liyee
                    if (!isAccepted){
                        text = "Accepted"
                    }
                    else{
                        text = "Dispatched"
                    }
                    //yee click hoone k baad ka saara process
                    setOnClickListener {
                        if (!isAccepted){ //Accept prrr message show krega
                            text = "Dispatch"
                            isAccepted = true
                            showToast("Order is Accepted.")
                        }
                        //Yha order dispatch click hoote hi delete ho jayega
                        else{
                            //Jaise hi wapis dispatch prr click krenge to message show k saath saath item bhi delete ho jayega
                            customerName.removeAt(adapterPosition)
                            notifyItemRemoved(adapterPosition)
                            showToast("Order is Dispatched.")
                        }
                    }
                }
            }
        }
        private fun showToast(message: String){
            Toast.makeText(context , message , Toast.LENGTH_SHORT).show()
        }
    }
}