package com.example.toolbar

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

class MainActivity : AppCompatActivity() {
    private lateinit var goToActButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        goToActButton = findViewById(R.id.button_go_to)

        goToActButton.setOnClickListener {
            Intent(this@MainActivity, SecondActivity::class.java).also{
                startActivity(it)
            }
        }

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.example_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when(item.itemId) {
            R.id.item1 -> {
                sequenceOf(Toast.makeText(this@MainActivity, "Item 1 clicked!", Toast.LENGTH_SHORT).show())
                return true
            }

            R.id.item2 -> {
                sequenceOf(Toast.makeText(this@MainActivity, "Item 2 clicked!", Toast.LENGTH_SHORT).show())
                return true
            }

            R.id.item3 -> {
                sequenceOf(Toast.makeText(this@MainActivity, "Item 3 clicked!", Toast.LENGTH_SHORT).show())
                return true
            }

            R.id.subItem1 -> {
                sequenceOf(Toast.makeText(this@MainActivity, "Subitem 1 clicked!", Toast.LENGTH_SHORT).show())
                return true
            }

            R.id.subItem2 -> {
                sequenceOf(Toast.makeText(this@MainActivity, "Subitem 2 clicked!", Toast.LENGTH_SHORT).show())
                return true
            }

            else -> {
                return super.onOptionsItemSelected(item)
            }
        }
    }
}