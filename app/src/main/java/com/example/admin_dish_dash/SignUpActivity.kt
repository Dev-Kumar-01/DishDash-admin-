package com.example.admin_dish_dash

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.Toast
import com.example.admin_dish_dash.databinding.ActivitySignUpBinding
import com.example.admin_dish_dash.model.UserModel
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.database

class SignUpActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var database: DatabaseReference
    private lateinit var email: String
    private lateinit var password: String
    private lateinit var userName: String
    private lateinit var nameOfRestaurant: String

    private val binding: ActivitySignUpBinding by lazy {
        ActivitySignUpBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        auth = Firebase.auth
        database = Firebase.database.reference

        binding.createAccountButton.setOnClickListener {
            //edittextview se text leega
            userName = binding.usernameET.text.toString().trim()
            nameOfRestaurant = binding.restaurantNameET.text.toString().trim()
            email = binding.emailOrPhoneET.text.toString().trim()
            password = binding.passwordET.text.toString().trim()

            if (userName.isBlank() || nameOfRestaurant.isBlank() || email.isBlank() || password.isBlank()) {
                Toast.makeText(this, "Please enter all the details", Toast.LENGTH_SHORT).show()
            }
            else {
                createAccount(email, password)
            }
        }

        binding.alreadyHaveAccountButton.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }

        val locationList = arrayOf("Delhi", "Ghaziabad", "Meerut", "Noida")
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, locationList)
        val autoCompleteTextView = binding.listOfLocation
        autoCompleteTextView.setAdapter(adapter)
    }

    private fun createAccount(email: String, password: String) {
        auth.createUserWithEmailAndPassword(email, password).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                Toast.makeText(this,"Account Successfully Created",Toast.LENGTH_SHORT).show()
                saveUserData()
                val intent = Intent(this, LoginActivity::class.java)
                startActivity(intent)
                finish()
            }
            else{
                Toast.makeText(this,"Account not created. Failed!!",Toast.LENGTH_SHORT).show()
                Log.d("Account", "createAccount: Failure",task.exception)
            }
        }
    }

    //Data save into database
    private fun saveUserData() {
        userName = binding.usernameET.text.toString().trim()
        nameOfRestaurant = binding.restaurantNameET.text.toString().trim()
        email = binding.emailOrPhoneET.text.toString().trim()
        password = binding.passwordET.text.toString().trim()
        val user = UserModel(userName,nameOfRestaurant,email,password)
        val userId : String = FirebaseAuth.getInstance().currentUser!!.uid
        //save user data at firebase database
        database.child("user").child(userId).setValue(user)
    }
}

