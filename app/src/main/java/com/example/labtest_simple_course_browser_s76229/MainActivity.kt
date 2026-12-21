package com.example.labtest_simple_course_browser_s76229

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.labtest_simple_course_browser_s76229.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    // TODO 1: declare binding as a lateinit ActivityMainBinding
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // TODO 2: inflate ActivityMainBinding with layoutInflater
        binding = ActivityMainBinding.inflate(layoutInflater)
        // TODO 3: call setContentView with the root of the binding
        setContentView(binding.root)
    }
}
