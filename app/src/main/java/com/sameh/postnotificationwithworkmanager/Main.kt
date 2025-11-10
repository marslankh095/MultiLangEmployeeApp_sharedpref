package com.sameh.postnotificationwithworkmanager

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class Main : BaseActivity() {

    private lateinit var etName: EditText
    private lateinit var etSalary: EditText
    private lateinit var btnAdd: Button
    private lateinit var btnlan: Button
    private lateinit var btnView: Button

    companion object {
        val employeeList = mutableListOf<Employee>()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etName = findViewById(R.id.etName)
        etSalary = findViewById(R.id.etSalary)
        btnAdd = findViewById(R.id.btnAdd)
        btnView = findViewById(R.id.btnView)
        btnlan = findViewById(R.id.btnlan)

        btnlan.setOnClickListener {
            startActivity(Intent(this, LanguageActivity::class.java))
        }

        btnAdd.setOnClickListener {
            val name = etName.text.toString()
            val salaryText = etSalary.text.toString()
            if (name.isNotEmpty() && salaryText.isNotEmpty()) {
                val salary = salaryText.toDouble()
                val employee = Employee(employeeList.size + 1, name, salary)
                employeeList.add(employee)
                Toast.makeText(
                    this,
                    "$name ${getString(R.string.added_success)}",
                    Toast.LENGTH_SHORT
                ).show()
                etName.text.clear()
                etSalary.text.clear()
            } else {
                Toast.makeText(this, getString(R.string.enter_all_details), Toast.LENGTH_SHORT)
                    .show()
            }
        }

        btnView.setOnClickListener {
            startActivity(Intent(this, EmployeeListActivity::class.java))
        }
    }
}

