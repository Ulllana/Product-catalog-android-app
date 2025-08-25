package com.example.registrationapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ItemsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_items)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val itemsList: RecyclerView = findViewById(R.id.itemsList)
        val items = arrayListOf<Item>()

        items.add(Item(1, "phone", "Huawei Pura 80 Pro", "A white smartphone.", "The Huawei Pura80 Pro smartphone, color white, is made in an elegant rounded case with dimensions of 163x76.1x8.3 mm and a weight of about 216 g. The second-generation Kunlun Glass coating withstands significant impacts and loads, protecting the device from damage. The smartphone supports wireless Wi-Fi, Bluetooth, NFC technologies and up to two nano-Sim cards in 2G, 3G, 4G LTE and 5G networks. The size of the UFS 4.0 internal memory is 512 GB, LPDDR5X RAM is 12 GB.", 89999))
        items.add(Item(2, "headphones", "Huawei FreeClip", "Purple wireless headphones.", "Huawei FreeClip wireless headphones are equipped with Bluetooth version 5.3 interface, which provides a stable and high—quality connection to a sound source - a smartphone, tablet, player, laptop and other devices.", 11750))
        items.add(Item(3, "game_console", "Sony PlayStation 5 Pro", "White game console.", "The PS5 Pro is an updated version of the PlayStation 5, which boasts upgraded features and performance. It is equipped with a powerful graphics processor, increased memory capacity and other nice additions.", 70887))

        itemsList.layoutManager = LinearLayoutManager(this)
        itemsList.adapter = ItemsAdapter(items, this)

    }
}