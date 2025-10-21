package com.coceracia.productos

import android.content.Context
import android.view.LayoutInflater
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.cardview.widget.CardView
import com.coceracia.productos.model.Product
import com.google.android.material.snackbar.Snackbar

class ProductCard(context: Context, val product: Product): CardView(context) {
    init {
        //Inflate the card layout
        val view = LayoutInflater.from(context).inflate(R.layout.item_card_product, this, true)

        //retrieve the components by ID
        val img = view.findViewById<ImageView>(R.id.imgProduct)
        val title = view.findViewById<TextView>(R.id.tvProductTitle)
        val price = view.findViewById<TextView>(R.id.tvProductPrice)

        //set params
        img.setImageResource(product.imgId)
        title.text = product.name
        price.text = "${product.price}€"

        //ACTIONS
        setOnClickListener {
            AlertDialog.Builder(context).setTitle(product.name).setMessage(product.description).setPositiveButton("Close", null).show()
        }

        setOnLongClickListener {
            Snackbar.make(this, "Product added to favs", Snackbar.LENGTH_SHORT).show()
            true
        }
    }
}