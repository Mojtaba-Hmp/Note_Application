package com.example.noteapplication.activities

import android.content.Intent
import android.content.SharedPreferences
import android.content.SharedPreferences.Editor
import android.os.Bundle
import android.text.TextUtils
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import com.example.noteapplication.R
import com.example.noteapplication.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding
    private lateinit var preferences: SharedPreferences
    private lateinit var editor: Editor
    override fun onCreate(savedInstanceState: Bundle?) {
        binding = DataBindingUtil.setContentView(this, R.layout.activity_login)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        preferences = androidx.preference.PreferenceManager.getDefaultSharedPreferences(this)
        editor = preferences.edit()
        editor.apply()

        val userRegistered: Boolean = preferences.getBoolean("userRegistered", false)

        if (userRegistered) {
            binding.enterButton.text = "ورود"
        }

        binding.enterButton.setOnClickListener {
            val userEditText = binding.usernameEditText.text.toString()
            val passEditText = binding.passwordEditText.text.toString()

            if (TextUtils.isEmpty(userEditText) || TextUtils.isEmpty(passEditText)) {
                Toast.makeText(this, "لطفا تمامی مقادیر را پر کنید", Toast.LENGTH_SHORT)
                    .show()
            } else {


                if (userRegistered) {
                    if (userEditText == preferences.getString(
                            "userSave",
                            ""
                        ) && passEditText == preferences.getString("passSave", "")
                    ) {
                        goToMainActivity()
                    } else {
                        Toast.makeText(
                            this,
                            "نام کاربری یا رمز عبور نادرست است",
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                } else {
                    editor.putString("userSave", userEditText).apply()
                    editor.putString("passSave", passEditText).apply()
                    editor.putBoolean("userRegistered", true).apply()

                    goToMainActivity()

                }

            }


        }


    }

    private fun goToMainActivity() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }
}