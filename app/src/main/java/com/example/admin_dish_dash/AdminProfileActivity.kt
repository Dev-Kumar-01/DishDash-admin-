package com.example.admin_dish_dash

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.admin_dish_dash.databinding.ActivityAdminProfileBinding

class AdminProfileActivity : AppCompatActivity() {
    private val binding : ActivityAdminProfileBinding by lazy {
        ActivityAdminProfileBinding.inflate(layoutInflater)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        binding.backButton.setOnClickListener {
            finish()
        }

        binding.nameET.isEnabled = false
        binding.addressET.isEnabled = false
        binding.emailET.isEnabled = false
        binding.phoneET.isEnabled = false
        binding.passwordET.isEnabled = false

        var isEnable = false
        binding.editButton.setOnClickListener {
            isEnable =! isEnable
            binding.nameET.isEnabled = isEnable
            binding.addressET.isEnabled = isEnable
            binding.emailET.isEnabled = isEnable
            binding.phoneET.isEnabled = isEnable
            binding.passwordET.isEnabled = isEnable

            if (isEnable){
                binding.nameET.requestFocus()
            }

        }

    }
}