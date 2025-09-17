package com.example.presensi_app

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.presensi_app.databinding.ActivityMainBinding
import com.example.presenthai.DialogExit
import com.google.android.material.snackbar.Snackbar
import java.util.Calendar


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var selectedDate: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initializeSelectedDate()

        setupSpinner()
        setupListener()
    }

    private fun initializeSelectedDate() {
        val calendar = Calendar.getInstance()
        val day = calendar.get(Calendar.DAY_OF_MONTH)
        val month = calendar.get(Calendar.MONTH)
        val year = calendar.get(Calendar.YEAR)
        selectedDate = "$day/${month+1}/$year"
    }

    private fun setupSpinner() {
        ArrayAdapter.createFromResource(
            this, R.array.attendance, android.R.layout.simple_spinner_item
        ) .also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            binding.spinnerStatus.adapter = adapter
        }
    }

    private fun setupListener(){
        with(binding) {
            showCalender .setOnDateChangeListener { view, year, month, dayOfMonth ->
                selectedDate = "$dayOfMonth/${month + 1}/$year"
            }
            spinnerStatus.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    parent: AdapterView<*>,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    val selectedItem = parent.getItemAtPosition(position).toString()
                    if (selectedItem == "Sakit") {
                        edtKeterangan.visibility = View.VISIBLE
                    } else {
                        edtKeterangan.visibility = View.GONE
                    }
                }

                override fun onNothingSelected(parent: AdapterView<*>) {}
            }

            btnSubmit.setOnClickListener {
                val time = String.format("%02d:%02d", timePicker.hour, timePicker.minute)
                val status = spinnerStatus.selectedItem.toString()
                var keterangan = ""

                if (edtKeterangan.visibility == View.VISIBLE) {
                    keterangan = edtKeterangan.text.toString()
                }

                val result =
                    "Presensi Sukses! Tanggal: $selectedDate, Waktu: $time, Status: $status"+if(keterangan.isNotEmpty())", Keterangan: $keterangan" else ""

                val snackbar = Snackbar.make(binding.root, result, Snackbar.LENGTH_LONG)
                snackbar.show()
            }

            btnExit.setOnClickListener {
                DialogExit().show(supportFragmentManager, "Exit")
            }
        }
    }
}