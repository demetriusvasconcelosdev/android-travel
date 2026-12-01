package dev.study.androidtravel

import android.app.Activity
import android.os.Bundle
import android.widget.*
import android.graphics.BitmapFactory
import org.json.JSONArray
import org.json.JSONObject
import java.net.URL
import java.net.URLEncoder

class MainActivity : Activity() {
    private lateinit var page: LinearLayout
    private fun label(title: String) = TextView(this).apply {
        text = title
        textSize = 22f
        setTextColor(0xff163949.toInt())
        setPadding(0, 24, 0, 24)
        page.addView(this)
    }
    private fun field(name: String) = EditText(this).apply { hint = name; page.addView(this) }
    private fun action(title: String, task: () -> Unit) {
        page.addView(Button(this).apply { text = title; setOnClickListener { task() } })
    }

    override fun onCreate(state: Bundle?) {
        super.onCreate(state)
        page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 96, 48, 96)
        }
        setContentView(ScrollView(this).apply { addView(page) })
        label("Minha viagem")

        val prompts = listOf("Distância em km", "Consumo em km/L", "Preço por litro em R$")
        val values = mutableListOf<Double>()
        fun step() {
            page.removeAllViews()
            if (values.size == 3) {
                val liters = values[0] / values[1]
                label("Combustível estimado")
                label("%.2f L  •  R$ %.2f".format(liters, liters * values[2]))
                action("Recomeçar") { values.clear(); step() }
                return
            }
            label("Etapa ${values.size + 1} de 3")
            val value = field(prompts[values.size])
            action("Continuar") {
                val number = value.text.toString().replace(',', '.').toDoubleOrNull()
                if (number == null || !number.isFinite() || number <= 0) value.error = "Informe um valor positivo"
                else { values.add(number); step() }
            }
        }
        action("Começar") { step() }
    }
}
