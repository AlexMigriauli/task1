package com.example.task1

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.task1.databinding.ItemCarBinding
import java.text.NumberFormat
import java.util.Locale

class CarAdapter(
    private val cars: List<Car>,
    private val onItemClick: (Car) -> Unit
) : RecyclerView.Adapter<CarAdapter.CarViewHolder>() {

    class CarViewHolder(val binding: ItemCarBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarViewHolder {
        val binding = ItemCarBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CarViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CarViewHolder, position: Int) {
        val car = cars[position]
        holder.binding.apply {
            tvCarName.text = car.name
            val format = NumberFormat.getCurrencyInstance(Locale.US)
            tvCarPrice.text = format.format(car.price)
            ivCar.setImageResource(car.imageResId)
            
            root.setOnClickListener { onItemClick(car) }
        }
    }

    override fun getItemCount() = cars.size
}
