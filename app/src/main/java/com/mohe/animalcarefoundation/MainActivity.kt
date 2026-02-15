package com.mohe.animalcarefoundation

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import kotlinx.android.synthetic.main.activity_main.*

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        Bphoto.setOnClickListener {
            supportFragmentManager.beginTransaction().replace(R.id.ff,fragmentphoto()).commit()
        }
        Bscrolle.setOnClickListener {
            supportFragmentManager.beginTransaction().replace(R.id.ff,FragmentScrolle()).commit()
        }
        Bvideo.setOnClickListener {
            supportFragmentManager.beginTransaction().replace(R.id.ff,FragmentVideo()).commit()
        }
        Bsound.setOnClickListener {
            supportFragmentManager.beginTransaction().replace(R.id.ff,FragmentSound()).commit()
        }
    }
}