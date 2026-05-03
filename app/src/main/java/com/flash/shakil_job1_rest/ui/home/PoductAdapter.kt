package com.flash.shakil_job1_rest.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.flash.shakil_job1_rest.data.model.Product
import com.flash.shakil_job1_rest.databinding.ItemProductBinding

class PoductAdapter(
    private val product: List<Product>,
    private val onClick: (Product) -> Unit
) : RecyclerView.Adapter<PoductAdapter.ViewHolder>(){

    inner class ViewHolder(val binding: ItemProductBinding) : RecyclerView.ViewHolder(binding.root)



    override fun onCreateViewHolder(
        p0: ViewGroup,
        p1: Int
    ): ViewHolder {
        val binding = ItemProductBinding.inflate(LayoutInflater.from(p0.context),p0,false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(flash: ViewHolder, p1: Int) {
        val product = product[p1]

        flash.binding.productTitle.text = product.title
        flash.binding.productPrice.text = "$${product.price}"
        flash.binding.productCategory.text = product.category
        Glide.with(flash.itemView.context)
            .load(product.image.firstOrNull())
            .into(flash.binding.productImage)
    }

    override fun getItemCount(): Int = product.size
}