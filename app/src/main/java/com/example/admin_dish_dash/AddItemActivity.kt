package com.example.admin_dish_dash

import android.app.Instrumentation.ActivityResult
import android.content.Intent
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContract
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.text.trimmedLength
import com.example.admin_dish_dash.databinding.ActivityAddItemBinding
import com.example.admin_dish_dash.model.AllMenu
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.storage.FirebaseStorage
import com.google.firebase.storage.StorageReference
import com.google.firebase.storage.UploadTask

class AddItemActivity : AppCompatActivity() {

    //Food Item details
    private lateinit var foodName: String
    private lateinit var foodPrice: String
    private lateinit var foodDescription: String
    private var foodImageUri: Uri? = null
    private lateinit var foodIngredient: String

    //Firebase variables
    private lateinit var auth: FirebaseAuth
    private lateinit var database: FirebaseDatabase

    private val binding: ActivityAddItemBinding by lazy {
        ActivityAddItemBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        //Initialization of firebase variables
        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()

        //Get data from the Add Item Button
        binding.addItemButton.setOnClickListener {
            foodName = binding.enterFoodName.text.toString().trim()
            foodPrice = binding.enterFoodPrice.text.toString().trim()
            foodDescription = binding.description.text.toString().trim()
            foodIngredient = binding.ingredient.text.toString().trim()

            if (foodName.isBlank() || foodPrice.isBlank() || foodDescription.isBlank() || foodIngredient.isBlank()) {
                Toast.makeText(this, "Enter all details", Toast.LENGTH_SHORT).show()
            } else if (foodImageUri == null) {
                Toast.makeText(this, "Please select an image", Toast.LENGTH_SHORT).show()
            } else {
                uploadData()
            }
        }

        binding.selectImage.setOnClickListener {
            pickImage.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
        }


        binding.backButton.setOnClickListener {
            finish()
        }
    }

    private fun uploadData() {
        val menuRef: DatabaseReference = database.getReference("menu")
        val newItemKey =
            menuRef.push().key //Generate new key for each item, taaki saare item alg alg store ho.....
                ?: return Toast.makeText(
                    this,
                    "Error: Could not generate item key",
                    Toast.LENGTH_SHORT
                ).show()
        if (newItemKey == null){
            Toast.makeText(this, "Error: Could not generate item key", Toast.LENGTH_SHORT).show()
            return
        }
        if (foodImageUri == null){
            Toast.makeText(this, "Please select an image first", Toast.LENGTH_SHORT).show()
            return
        }

        val storageRef = FirebaseStorage.getInstance().reference
        val imageRef = storageRef.child("menu_images/${newItemKey}.jpg")

        // Log details for debugging
        Log.d("FirebaseUpload", "Uploading to: ${imageRef.path}, Uri: $foodImageUri")

        val uploadTask = imageRef.putFile(foodImageUri!!)

        uploadTask.addOnSuccessListener {
            imageRef.downloadUrl.addOnSuccessListener { downloadUrl ->
                val newItem = AllMenu(
                    foodName = foodName,
                    foodPrice = foodPrice,
                    foodDescription = foodDescription,
                    foodImage = downloadUrl.toString(),
                    foodIngredient = foodIngredient
                )
                menuRef.child(newItemKey).setValue(newItem)
                    .addOnSuccessListener {
                        Toast.makeText(
                            this,
                            "Item uploaded successfully",
                            Toast.LENGTH_SHORT
                        ).show()
                        finish()
                    }
                    .addOnFailureListener {
                        Toast.makeText(this, "Failed to save item data", Toast.LENGTH_SHORT)
                            .show()
                    }
            }
        }.addOnFailureListener {
            Toast.makeText(this, "Image upload failed: ${it.message}", Toast.LENGTH_SHORT)
                .show()
        }
    }


    //This is for picking image from gallery
    private val pickImage = registerForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            binding.selectedImage.setImageURI(uri)
            foodImageUri = uri
            Log.d("FirebaseUpload", "Image selected: $uri")
        } else {
            Toast.makeText(this, "No image selected", Toast.LENGTH_SHORT).show()
        }
    }

}