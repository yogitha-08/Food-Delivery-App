package com.foodie.express.activities

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.foodie.express.databinding.ActivityOtpVerificationBinding
import com.foodie.express.models.User
import com.foodie.express.utils.DataRepository
import com.foodie.express.utils.PreferencesManager
import com.foodie.express.R

class OTPVerificationActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOtpVerificationBinding
    private lateinit var preferencesManager: PreferencesManager
    private val otpFields = mutableListOf<EditText>()
    private var currentMobileNumber = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOtpVerificationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        preferencesManager = PreferencesManager(this)

        setupOTPFields()
        setupClickListeners()
    }

    private fun setupOTPFields() {
        otpFields.addAll(listOf(
            binding.etOTP1, binding.etOTP2, binding.etOTP3,
            binding.etOTP4, binding.etOTP5, binding.etOTP6
        ))

        // Setup auto-focus between OTP fields
        otpFields.forEachIndexed { index, editText ->
            editText.addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                    if (s?.length == 1 && index < otpFields.size - 1) {
                        otpFields[index + 1].requestFocus()
                    } else if (s?.isEmpty() == true && index > 0) {
                        otpFields[index - 1].requestFocus()
                    }
                }

                override fun afterTextChanged(s: Editable?) {}
            })
        }
    }

    private fun setupClickListeners() {
        binding.btnSendOTP.setOnClickListener {
            val mobileNumber = binding.etMobileNumber.text.toString().trim()

            if (mobileNumber.length == 10) {
                currentMobileNumber = mobileNumber
                showOTPInputs()
                Toast.makeText(this, getString(R.string.otp_sent), Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, getString(R.string.invalid_mobile), Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnVerify.setOnClickListener {
            val enteredOTP = getEnteredOTP()
            if (verifyOTP(enteredOTP)) {
                // Save user data and navigate to location selection
                val user = User(currentMobileNumber, "")
                preferencesManager.saveUser(user)

                val intent = Intent(this, LocationSelectionActivity::class.java)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, getString(R.string.invalid_otp), Toast.LENGTH_SHORT).show()
                clearOTPFields()
            }
        }
    }

    private fun showOTPInputs() {
        binding.tvOTPSent.visibility = View.VISIBLE
        binding.layoutOTPInputs.visibility = View.VISIBLE
        binding.btnVerify.visibility = View.VISIBLE
        binding.etOTP1.requestFocus()
    }

    private fun getEnteredOTP(): String {
        return otpFields.joinToString("") { it.text.toString() }
    }

    private fun verifyOTP(enteredOTP: String): Boolean {
        return DataRepository.getValidOTPs().contains(enteredOTP)
    }

    private fun clearOTPFields() {
        otpFields.forEach { it.text.clear() }
        binding.etOTP1.requestFocus()
    }
}