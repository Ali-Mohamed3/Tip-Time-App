package com.example.tiptimeapp

import android.os.Bundle
import android.os.PersistableBundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.tiptimeapp.databinding.ActivityMainBinding
import com.google.android.material.snackbar.BaseTransientBottomBar
import com.google.android.material.snackbar.Snackbar
import kotlin.math.floor

class MainActivity : AppCompatActivity() {
    private var total = 0.0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        total = savedInstanceState?.getDouble("total") ?: 0.0
        binding.resultAmount.text = total.toString()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left+32, systemBars.top+32, systemBars.right+32, systemBars.bottom+32)
            insets
        }
        binding.calBtn.setOnClickListener {
            val value = binding.costEt.text.toString()
            var cost = if(!value.isBlank()){
                binding.costEt.text.toString().toDouble()
            } else {
                0.0
            }



            val checkedRB = binding.group.checkedRadioButtonId
            val tip = when(checkedRB){
                R.id.amazing_rb -> .2
                R.id.good_rb -> .18
                else -> .15
            }
            total = cost * tip
            if(binding.roundUpSwitch.isChecked)
                total = floor(total)

            binding.resultAmount.text = "$$total"
            Snackbar.make(binding.root,"Do you want reset?" , BaseTransientBottomBar.LENGTH_INDEFINITE)
                .setAction("Proceed"){
                    binding.costEt.text?.clear()
                    binding.group.check(R.id.amazing_rb)
                    binding.roundUpSwitch.isChecked = true
                    binding.resultAmount.text="0.0"
                    total = 0.0

                }.show()
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putDouble("total",total)

    }
}