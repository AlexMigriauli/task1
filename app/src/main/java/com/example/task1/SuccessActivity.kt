package com.example.task1

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.task1.databinding.ActivitySuccessBinding

/**
 * Page 3: Final Stage
 * Displays order confirmation and the item that was purchased.
 */
class SuccessActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySuccessBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySuccessBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Retrieve the purchased car info to display on the final page
        val car = intent.getParcelableExtra<Car>("EXTRA_CAR")
        car?.let {
            binding.ivSuccessItem.setImageResource(it.imageResId)
            binding.tvSuccessItemName.text = it.name
        }

        binding.btnGoToFirstPage.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            // Clear the activity stack so the user starts fresh on Page 1
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }
}
