package com.zubayer.firebase

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.zubayer.firebase.databinding.ActivityHomeBinding
import com.zubayer.firebase.viewModel.AuthViewModel

class HomeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHomeBinding
    private lateinit var auth: FirebaseAuth
    private val viewModel: AuthViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        auth = FirebaseAuth.getInstance()
        binding.tvEmail.text = auth.currentUser?.email
        binding.btnLogout.setOnClickListener {
            Toast.makeText(this, "Successfully Logged Out", Toast.LENGTH_SHORT).show()
            viewModel.logOut()
            startActivity(Intent(this, SignInActivity::class.java))
            finishAffinity()
        }

    }
}