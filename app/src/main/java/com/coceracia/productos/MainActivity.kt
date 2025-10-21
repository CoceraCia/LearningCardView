package com.coceracia.productos

import android.os.Bundle
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.coceracia.productos.model.Product

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        supportActionBar?.hide()

        val container = findViewById<LinearLayout>(R.id.LinearLayoutForCards)

        val productsList = listOf<Product>(
            Product("PlayStation 5", 499.99, R.drawable.ps5, "Sony's next-generation console with ultra-fast SSD, 4K gaming, and DualSense controller support."),
            Product("PS 5 Digital Edition", 449.99, R.drawable.ps5digital, "Disc-free version of the PS5 offering the same performance with digital-only games."),
            Product("Xbox Series X", 499.99, R.drawable.xboxx, "Microsoft’s most powerful console with true 4K gaming and 1TB SSD storage."),
            Product("Xbox Series S", 349.99, R.drawable.xboxs, "Compact and affordable Xbox console with digital gaming and fast load times."),
            Product("Nintendo Switch OLED", 349.99, R.drawable.nswitch_oled, "Hybrid console with a vibrant 7-inch OLED screen and improved audio for handheld play."),
            Product("Nintendo Switch Lite", 199.99, R.drawable.switch_lite, "Portable-only version of the Switch, lightweight and designed for handheld gaming."),
            Product("Steam Deck OLED", 549.99, R.drawable.steam_deck, "Valve’s handheld gaming PC with OLED display and SteamOS system."),
            Product("ASUS ROG Ally X", 699.99, R.drawable.asus_rog_ally_x, "High-performance handheld console running Windows, ideal for AAA and Xbox Game Pass."),
            Product("PlayStation Portal", 199.99, R.drawable.psportal, "Remote Play device for streaming PS5 games over Wi-Fi with an 8-inch LCD screen.")
        )

        for (p in productsList){
            val card = ProductCard(this, p)
            container.addView(card)
        }

    }
}