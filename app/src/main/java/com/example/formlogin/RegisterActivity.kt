package com.example.formlogin

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputLayout

class RegisterActivity : AppCompatActivity() {

    // Deklarasi variabel di level kelas agar bisa diakses di semua fungsi
    private lateinit var etName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var etConfirmPassword: EditText
    
    private lateinit var tilName: TextInputLayout
    private lateinit var tilEmail: TextInputLayout
    private lateinit var tilPassword: TextInputLayout
    private lateinit var tilConfirmPassword: TextInputLayout

    private lateinit var cbHobby1: CheckBox
    private lateinit var cbHobby2: CheckBox
    private lateinit var cbHobby3: CheckBox
    private lateinit var cbHobby4: CheckBox

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        // Inisialisasi variabel (hanya sekali panggil findViewById)
        etName = findViewById(R.id.etName)
        etEmail = findViewById(R.id.etEmailReg)
        etPassword = findViewById(R.id.etPasswordReg)
        etConfirmPassword = findViewById(R.id.etConfirmPassword)
        
        tilName = findViewById(R.id.tilName)
        tilEmail = findViewById(R.id.tilEmailReg)
        tilPassword = findViewById(R.id.tilPasswordReg)
        tilConfirmPassword = findViewById(R.id.tilConfirmPassword)

        cbHobby1 = findViewById(R.id.cbHobby1)
        cbHobby2 = findViewById(R.id.cbHobby2)
        cbHobby3 = findViewById(R.id.cbHobby3)
        cbHobby4 = findViewById(R.id.cbHobby4)

        val spinnerOrigin = findViewById<Spinner>(R.id.spinnerOrigin)
        val btnRegister = findViewById<Button>(R.id.btnRegister)

        // Setup Spinner
        val origins = arrayOf("Earthly Realm", "Shadow Realm", "The Abyss", "Ethereal Plane")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, origins)
        spinnerOrigin.adapter = adapter

        // Real-time Validation
        val validationWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                validateFields(false)
            }
        }
        
        etEmail.addTextChangedListener(validationWatcher)
        etPassword.addTextChangedListener(validationWatcher)
        etConfirmPassword.addTextChangedListener(validationWatcher)

        // Gesture Interaction: Long Press
        btnRegister.setOnLongClickListener {
            Toast.makeText(this, getString(R.string.long_press_toast), Toast.LENGTH_SHORT).show()
            true
        }

        btnRegister.setOnClickListener {
            if (validateFields(true)) {
                showConfirmationDialog()
            }
        }
    }

    private fun validateFields(showErrors: Boolean): Boolean {
        var isValid = true

        // Validasi Nama
        if (etName.text.isEmpty()) {
            if (showErrors) tilName.error = getString(R.string.error_empty)
            isValid = false
        } else tilName.error = null

        // Validasi Email
        val email = etEmail.text.toString()
        if (email.isEmpty()) {
            if (showErrors) tilEmail.error = getString(R.string.error_empty)
            isValid = false
        } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            tilEmail.error = getString(R.string.error_email)
            isValid = false
        } else tilEmail.error = null

        // Validasi Password
        if (etPassword.text.isEmpty()) {
            if (showErrors) tilPassword.error = getString(R.string.error_empty)
            isValid = false
        } else tilPassword.error = null

        // Validasi Konfirmasi Password
        if (etConfirmPassword.text.toString() != etPassword.text.toString()) {
            tilConfirmPassword.error = getString(R.string.error_password_match)
            isValid = false
        } else tilConfirmPassword.error = null

        // Validasi Hobi (Min 3)
        val selectedHobbies = listOf(cbHobby1, cbHobby2, cbHobby3, cbHobby4).count { it.isChecked }
        if (selectedHobbies < 3) {
            if (showErrors) Toast.makeText(this, getString(R.string.error_hobby), Toast.LENGTH_SHORT).show()
            isValid = false
        }

        return isValid
    }

    private fun showConfirmationDialog() {
        AlertDialog.Builder(this)
            .setTitle(getString(R.string.reg_dialog_title))
            .setMessage(getString(R.string.reg_dialog_message))
            .setPositiveButton(getString(R.string.reg_dialog_yes)) { _, _ ->
                Toast.makeText(this, "The contract is sealed.", Toast.LENGTH_LONG).show()
                finish()
            }
            .setNegativeButton(getString(R.string.reg_dialog_no), null)
            .show()
    }
}