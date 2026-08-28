package com.acme.profile

import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment

class ProfileScreen : Fragment() {

    fun bind(binding: ProfileBinding, authManager: AuthManager) {
        val userName: TextView = binding.userName
        userName.text = authManager.getIdentity()?.userName

        val dobField: EditText = binding.dobField
        val phoneField: EditText = binding.phoneField

        val emailLabel: TextView = binding.emailLabel
        emailLabel.text = "Email"

        val screenTitle: TextView = binding.screenTitle
        screenTitle.text = "Your profile"
    }
}
