package com.example.suitmedia_intern

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy

class FirstScreen : AppCompatActivity() {
    private val notification = mutableStateOf<PalindromeNotificationState?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.first_screen)
        val nameInput = findViewById<EditText>(R.id.nameInput)
        val palindromeInput = findViewById<EditText>(R.id.palindromeInput)
        findViewById<ComposeView>(R.id.notificationComposeView).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent { PalindromeNotification(notification.value) { notification.value = null } }
        }
        findViewById<Button>(R.id.checkButton).setOnClickListener {
            val value = palindromeInput.text.toString().filter { it.isLetterOrDigit() }.lowercase()
            val isPalindrome = value.isNotEmpty() && value == value.reversed()
            notification.value = PalindromeNotificationState(if (isPalindrome) "isPalindrome" else "not palindrome", isPalindrome, System.nanoTime())
        }
        findViewById<Button>(R.id.nextButton).setOnClickListener {
            startActivity(Intent(this, SecondScreen::class.java).putExtra(SecondScreen.EXTRA_NAME, nameInput.text.toString()))
        }
    }
}
