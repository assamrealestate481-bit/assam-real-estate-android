package com.assamrealestate.app

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AgentRegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_agent_register)

        val etName = findViewById<EditText>(R.id.etAgentName)
        val etRera = findViewById<EditText>(R.id.etReraId)

        findViewById<Button>(R.id.btnSubmitAgent).setOnClickListener {
            val name = etName.text.toString().trim()
            val rera = etRera.text.toString().trim()
            if (name.isEmpty() || rera.isEmpty()) {
                Toast.makeText(this, "Enter name and RERA ID", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val ref = FirebaseSyncManager.database().getReference("agents").push()
            ref.setValue(mapOf("name" to name, "rera" to rera))
            Toast.makeText(this, "Submitted", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
