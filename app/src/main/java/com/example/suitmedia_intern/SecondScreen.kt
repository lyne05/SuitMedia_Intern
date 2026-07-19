package com.example.suitmedia_intern

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondScreen : AppCompatActivity() {
    private lateinit var selectedUser: TextView
    override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContentView(R.layout.second_screen); findViewById<TextView>(R.id.nameText).text = intent.getStringExtra(EXTRA_NAME).orEmpty().ifBlank { "-" }; selectedUser = findViewById(R.id.selectedUserText); findViewById<Button>(R.id.chooseUserButton).setOnClickListener { startActivityForResult(Intent(this, ThirdScreen::class.java), REQUEST_USER) } }
    @Deprecated("Deprecated in Java") override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) { super.onActivityResult(requestCode, resultCode, data); if (requestCode == REQUEST_USER && resultCode == RESULT_OK) selectedUser.text = data?.getStringExtra(ThirdScreen.EXTRA_SELECTED_NAME).orEmpty().ifBlank { getString(R.string.selected_user_name) } }
    companion object { const val EXTRA_NAME = "extra_name"; private const val REQUEST_USER = 100 }
}
