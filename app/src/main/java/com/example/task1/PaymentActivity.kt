package com.example.task1

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.task1.databinding.ActivityPaymentBinding
import java.text.NumberFormat
import java.util.Locale

/**
 * Page 2: Calculation and Order
 * Displays selected item details and calculates total based on discounts and shipping.
 */
class PaymentActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPaymentBinding
    private var currentCar: Car? = null
    private var basePrice: Double = 0.0
    private var discount: Double = 0.05
    private var shippingCost: Double = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPaymentBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Data Retrieval: Get car information transferred from the previous page
        currentCar = intent.getParcelableExtra<Car>("EXTRA_CAR")
        if (currentCar == null) {
            finish()
            return
        }

        basePrice = currentCar!!.price
        
        // Initial display of the item information
        binding.ivItem.setImageResource(currentCar!!.imageResId)
        binding.tvItemName.text = currentCar!!.name
        val format = NumberFormat.getCurrencyInstance(Locale.US)
        binding.tvItemPrice.text = format.format(basePrice)

        // Automatically update total with initial 5% discount
        updateTotal()

        // Discount Logic: User can remove the discount
        binding.chipDiscount.setOnCloseIconClickListener {
            discount = 0.0
            binding.chipDiscount.visibility = android.view.View.GONE
            updateTotal()
        }

        // Delivery Terms Logic
        binding.rgShipping.setOnCheckedChangeListener { _, checkedId ->
            // Standard: $0, Express: $1,700
            shippingCost = if (checkedId == R.id.rbExpress) 1700.0 else 0.0
            updateTotal()
        }

        // Navigation: Go to the final confirmation page
        binding.btnPay.setOnClickListener {
            val intent = Intent(this, SuccessActivity::class.java).apply {
                putExtra("EXTRA_CAR", currentCar) // Pass data to the 3rd page
            }
            startActivity(intent)
        }
    }

    /**
     * Mathematical Calculation for the Total Cost
     */
    private fun updateTotal() {
        val discountedPrice = basePrice * (1 - discount)
        val total = discountedPrice + shippingCost
        val format = NumberFormat.getCurrencyInstance(Locale.US)
        binding.tvTotalPrice.text = format.format(total)
    }
}
