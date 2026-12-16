
package com.noxvoice.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 32, 24, 24)
            setBackgroundColor(Color.rgb(18, 18, 18))
        }

        val title = TextView(this).apply {
            text = "NoX Voice"
            textSize = 30f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "AI Burmese Voice Studio"
            textSize = 14f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        val input = EditText(this).apply {
            hint = "မြန်မာစာ ထည့်သွင်းပါ..."
            textSize = 18f
            setTextColor(Color.WHITE)
            setHintTextColor(Color.GRAY)
            minLines = 5
            gravity = Gravity.TOP
        }

        val voiceLabel = TextView(this).apply {
            text = "ရွေးချယ်မည့် အသံ"
            textSize = 16f
            setTextColor(Color.WHITE)
        }

        val voices = Spinner(this).apply {
            adapter = ArrayAdapter(
                this@MainActivity,
                android.R.layout.simple_spinner_dropdown_item,
                listOf(
                    "Deep Male Voice",
                    "Normal Male Voice",
                    "Cinematic Male Voice",
                    "Natural Male Voice"
                )
            )
        }

        val generate = Button(this).apply {
            text = "Generate Voice"
            setOnClickListener {
                Toast.makeText(
                    this@MainActivity,
                    "Voice engine မချိတ်ဆက်ရသေးပါ",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(input)
        layout.addView(voiceLabel)
        layout.addView(voices)
        layout.addView(generate)

        setContentView(layout)
    }
}
