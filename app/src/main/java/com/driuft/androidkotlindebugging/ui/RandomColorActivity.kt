
package com.driuft.androidkotlindebugging.ui

import android.graphics.Color
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.driuft.androidkotlindebugging.R
import java.util.Random

class RandomColorActivity : AppCompatActivity() {

    private val rootView: View
        get() = findViewById(android.R.id.content)

    private var previousColor = Color.WHITE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_random_color)

        rootView.setOnClickListener {
            it.setBackgroundColor(getRandomColor())
        }
    }

    private fun getRandomColor(): Int {
        val rnd = Random()
        var color: Int

        do {
            color = Color.rgb(
                rnd.nextInt(256),
                rnd.nextInt(256),
                rnd.nextInt(256)
            )
        } while (color == Color.WHITE || color == previousColor)

        previousColor = color

        return color
    }
}