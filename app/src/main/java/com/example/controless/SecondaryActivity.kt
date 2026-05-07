package com.example.controless

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.controless.databinding.ActivitySecondaryBinding

class SecondaryActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySecondaryBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySecondaryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val name = intent.getStringExtra("USER_NAME")

        binding.tvName.text = name


        val bundle = intent.extras
        val miHeroe = bundle?.getParcelable<Heroe>("USER_NAME")
        binding.tvName.text = miHeroe?.nombre
        binding.tvName.text = bundle?.getString("USER_NAME")
    }

}
