package com.example.controless

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.controless.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSend.setOnClickListener {

            val miHeroe = Heroe("jolis", "1")

            val bundle = Bundle(). apply {
                putString ("USER_NAME", binding.txtName.text.toString();
                putInt("USER_AGE", 50)
                putBoolean ("IS_STUDENT", true)
                HeroputParcelable("USER_HEROE", miHeroe)
            }
                val intent = Intent(this, SecondaryActivity)
                intent.putExtras(bundle)
                startActivity(intent)



        }
    }
}
