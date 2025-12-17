package com.guy.class26a_and_5

import android.graphics.Color
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.guy.class26a_and_5.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    var fragmentList = FragmentList()
    var fragmentMap = FragmentMap()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }




        supportFragmentManager
            .beginTransaction()
            .add(R.id.layLst, fragmentList)
            .add(R.id.layMap, fragmentMap)
            .commit()


        binding.lblInfo.setOnClickListener {
            fragmentList.update("Avihu Pinchasov")
        }

        val listener: MyCallBack = object : MyCallBack {
            override fun trigged() {
                lightOn()
            }
        }

        fragmentList.setListener(listener)


        fragmentList.setListener(object : MyCallBack {
            override fun trigged() {
                lightOn()
            }
        })


        fragmentList.setListener { lightOn() }
    }

    fun lightOn() {
        binding.lblInfo.text = "Light On"
        binding.lblInfo.setTextColor(Color.YELLOW)

        fragmentMap.zoom(32.0853, 34.7818)
    }
}
















