package tn.esprit.nascar


import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.CheckBox

import androidx.appcompat.app.AppCompatActivity
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.view.ActionMode
import tn.esprit.nascar.services.AuthService
import androidx.core.content.edit
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import org.intellij.lang.annotations.Pattern
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import tn.esprit.nascar.models.User
import tn.esprit.nascar.remote.MyRetrofit
import tn.esprit.nascar.remote.UserAPI

class Login : AppCompatActivity() {
    private lateinit var authService: AuthService
    private lateinit var sp: SharedPreferences
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        sp=getSharedPreferences("login", MODE_PRIVATE)
        val editSp=sp.edit()
        findViewById<EditText>(R.id.emailEditText).setText(sp.getString("email",""))

        findViewById<Button>(R.id.loginButton).setOnClickListener(){
            val emailEt = findViewById<TextInputLayout>(R.id.emailLayout)
            val emailEti=findViewById<TextInputEditText>(R.id.emailEditText)
            val passwordEt = findViewById<TextInputLayout>(R.id.passwordLayout)
            val passwordEti = findViewById<TextInputEditText>(R.id.passwordEditText)
            if(findViewById<CheckBox>(R.id.rememberMeCheckBox).isChecked){
                editSp.putString("email",emailEti.text.toString())
                editSp.apply()
            }
            if (validateEmail(emailEti.text.toString(),emailEt).and( validatePassword(passwordEti.text.toString(),passwordEt))){
                val user= User(emailEti.text.toString(), passwordEti.text.toString())
                val retrofit = MyRetrofit.getRetrofit().create(UserAPI::class.java)
                retrofit.login(user).enqueue(object : Callback<User>{
                    override fun onResponse(call: Call<User>, response: Response<User>) {
                        if (response.isSuccessful){
                            if(findViewById<CheckBox>(R.id.rememberMeCheckBox).isChecked){
                                editSp.putString("email",response.body()!!.email.toString()).apply()
                            }
                            val intent = Intent(applicationContext, MainActivity::class.java)
                            startActivity(intent)
                            finish()
                        }else{
                            Toast.makeText(this@Login, response.errorBody()!!.toString(), Toast.LENGTH_SHORT).show()

                        }
                    }
                    override fun onFailure(call: Call<User>, t: Throwable) {
                        Toast.makeText(this@Login, t.message, Toast.LENGTH_SHORT).show()
                    }
                })

            }
       }
        findViewById<Button>(R.id.signUpButton).setOnClickListener(){

        }
    }

    fun validateEmail(email: String,loginEt: TextInputLayout): Boolean {
        when {
            Patterns.EMAIL_ADDRESS.matcher(email).matches().not() -> {
                loginEt.error = "Invalid email"
                loginEt.requestFocus()
                return false
            }
            else -> {
                loginEt.isErrorEnabled = false
                return true
            }
        }
    }

    fun validatePassword(password: String,passwordEt:TextInputLayout): Boolean {
        when {
            password.length < 6 -> {
                passwordEt.error = "Password must be at least 6 characters"
                return false
            }
            else ->{
                passwordEt.isErrorEnabled=false
                return true
            }
        }
    }
}


