package com.example.application

import android.content.ContentValues.TAG
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.application.ui.theme.ApplicationTheme
import android.widget.Toast
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val videoId = "dQw4w9WgXcQ"
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse("vnd.youtube:$videoId"))

        startActivity(intent)
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart Called")
        val toast = Toast.makeText(this, "onStart Called",
            Toast.LENGTH_LONG)
        toast.show()
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume Called")
        val toast = Toast.makeText(this, "onResume Called",
            Toast.LENGTH_LONG)
        toast.show()
    }

    override fun onRestart() {
        super.onRestart()
        Log.d(TAG, "onRestart Called")
        val toast = Toast.makeText(this, "onRestart Called",
            Toast.LENGTH_LONG)
        toast.show()
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause Called")
        val toast = Toast.makeText(this, "onPause Called",
            Toast.LENGTH_LONG)
        toast.show()
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop Called")
        val toast = Toast.makeText(this, "onStop Called",
            Toast.LENGTH_LONG)
        toast.show()
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy Called")
        val toast = Toast.makeText(this, "onDestroy Called",
            Toast.LENGTH_LONG)
        toast.show()
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ApplicationTheme {
        Greeting("Android")
    }
}