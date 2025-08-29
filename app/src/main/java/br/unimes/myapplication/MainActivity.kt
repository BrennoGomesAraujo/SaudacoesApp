package br.unimes.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
import androidx.appcompat.app.AlertDialog

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val edtname = findViewById<EditText>(R.id.edit_name)
        val btnMulti = findViewById<Button>(R.id.btn_mult)

        btnMulti.setOnClickListener {
            val edtname = edtname.text.toString()
            val builder = AlertDialog.Builder(this)

            builder.setTitle("Saudaçôes")
            builder.setMessage("Olá!  : $edtname")
            val alert = builder.create()
            alert.show()
        }

    }
}