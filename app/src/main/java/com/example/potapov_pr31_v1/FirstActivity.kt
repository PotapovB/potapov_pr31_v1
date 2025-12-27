package com.example.potapov_pr31_v1

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.view.View
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import android.content.SharedPreferences
import android.content.Context
import android.content.Intent

class FirstActivity : AppCompatActivity() {

    private lateinit var login: EditText
    private lateinit var password: EditText
    private lateinit var btnReg: Button
    private lateinit var pref: SharedPreferences
    private val PREFS_NAME = "prefs"
    private val KEY_LOGIN = "login"
    private val KEY_PASSWORD = "password"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_first)


        login = findViewById(R.id.editTextLogin)
        password = findViewById(R.id.editTextPassword)
        btnReg = findViewById(R.id.btnReg)

        pref = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

        val savedLogin = pref.getString(KEY_LOGIN, "")
        val savedPassword = pref.getString(KEY_PASSWORD, "")
        if (!savedLogin.isNullOrEmpty()) {
            login.setText(savedLogin)
        }
        if (!savedPassword.isNullOrEmpty()) {
            password.setText(savedPassword)
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    //регистрация
     fun Registration(view: View){
         val login: String = login.text.toString()
         val password: String = password.text.toString()

         if (login.isNotEmpty() && password.isNotEmpty()){
             if (password.length < 8){
                 val alert = AlertUtils.ShowAlert("Ошибка", "Пароль должен содержать минимум 8 символов", this)
             }
             else{
                 SaveLogPas(login, password)
                 val intent = Intent(this, SecondActivity::class.java)
                 startActivity(intent)
                 finish()
             }
         }
         else{
             val alert = AlertUtils.ShowAlert("Ошибка", "Введите логин и пароль", this)
         }
     }

    //показ диалогового окна
    object AlertUtils {
        fun ShowAlert(title: String, message: String, context: Context) {
            AlertDialog.Builder(context)
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton("Ок", null)
                .create()
                .show()
        }
    }

    //сохранение логина и пароля
    private fun SaveLogPas(login: String, password: String) {
        val editor = pref.edit()
        editor.putString(KEY_LOGIN, login)
        editor.putString(KEY_PASSWORD, password)
        editor.apply()
    }
}