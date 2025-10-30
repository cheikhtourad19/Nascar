package tn.esprit.nascar.services

import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.core.content.ContextCompat.startActivity
import com.google.firebase.auth.FirebaseAuth
import tn.esprit.nascar.MainActivity

class AuthService {

    private lateinit var auth: FirebaseAuth


    constructor(){
        this.auth=FirebaseAuth.getInstance()
    }

     fun  login(email: String, password: String,context: Context) {
         auth.signInWithEmailAndPassword(email, password)
             .addOnCompleteListener { task ->
                 if (task.isSuccessful) {
                     Toast.makeText(context, "Login successful ✅", Toast.LENGTH_SHORT).show()
                     val intent=Intent(context,MainActivity::class.java)
                     startActivity(context,intent,null)
                 } else {
                     Toast.makeText(context, "Login failed: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                 }
             }
    }

    fun register(email: String, password: String,context: Context) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    Toast.makeText(context, "Account created 🎉", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(context, "Registration failed: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                }
            }
    }




}