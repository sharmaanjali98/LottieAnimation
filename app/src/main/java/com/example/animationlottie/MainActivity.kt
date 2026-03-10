package com.example.animationlottie

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.animationlottie.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.lottieView.setAnimation(R.raw.business)
        binding.lottieView.playAnimation()
       // binding.lottieView.playAnimation()
      //  binding.lottieView.pauseAnimation()
        binding.lottieView.resumeAnimation()
        binding.lottieView.cancelAnimation()
        binding.lottieView.speed = 2f


        binding.btnStart.setOnClickListener {
            binding.lottieView.playAnimation()
        }


        binding.btnPause.setOnClickListener {
            binding.lottieView.pauseAnimation()
        }
    }
}