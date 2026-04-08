package com.example.task1

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.example.task1.databinding.ActivityMainBinding

/**
 * Page 1: Product Selection
 * This activity displays a list of cars available for selection.
 * Note: Please move photo1.jpg, photo2.jpg, photo3.jpg, and photo4.jpg 
 * to the 'app/src/main/res/drawable' folder for them to be accessible.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // List of cars with updated drawable resources
        val cars = listOf(
            Car("BMW M3 (F80 generation)", 38000.0, R.drawable.photo1),
            Car("Mercedes-Benz CLA-Class (Second Generation)", 46400.0, R.drawable.photo2),
            Car("Porsche 911 GT3 RS (991.1 Generation)", 189000.0, R.drawable.photo3),
            Car("Ferrari 488 Spider", 260000.0, R.drawable.photo4)
        )

        // Initialize the adapter with a click listener
        val adapter = CarAdapter(cars) { car ->
            val intent = Intent(this, PaymentActivity::class.java).apply {
                putExtra("EXTRA_CAR", car)
            }
            startActivity(intent)
        }

        binding.rvCars.apply {
            layoutManager = GridLayoutManager(this@MainActivity, 2)
            this.adapter = adapter
        }
    }
}
