package ayu.pember.tugas2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.pow

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Binding UI
        val edNama = findViewById<EditText>(R.id.edNama)
        val extBerat = findViewById<EditText>(R.id.extBerat)
        val extTinggi = findViewById<EditText>(R.id.extTinggi)
        val btnHitung = findViewById<Button>(R.id.btnHitung)
        val tvHasil = findViewById<TextView>(R.id.tvHasil)

        btnHitung.setOnClickListener {

            val nama = edNama.text.toString().trim()
            val beratStr = extBerat.text.toString().trim()
            val tinggiStr = extTinggi.text.toString().trim()

            // Validasi input
            if (nama.isEmpty() || beratStr.isEmpty() || tinggiStr.isEmpty()) {
                tvHasil.text = "Semua data harus diisi!"
                return@setOnClickListener
            }

            val berat = beratStr.toDouble()
            val tinggi = tinggiStr.toDouble() / 100 // cm ke meter

            val bmi = berat / tinggi.pow(2)

            val kategori = when {
                bmi < 18.5 -> "Kurus"
                bmi < 25 -> "Normal"
                bmi < 30 -> "Overweight"
                else -> "Obesitas"
            }

            tvHasil.text = """
                Nama: $nama
                BMI: %.2f
                Kategori: $kategori
            """.trimIndent().format(bmi)
        }
    }
}