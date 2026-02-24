
package com.example.evaluacion;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class ContactActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact);

        Button btnLinkedin = findViewById(R.id.btnLinkedin);
        Button btnLlamar = findViewById(R.id.btnLlamar);
        Button btnEmail = findViewById(R.id.btnEmail);
        Button btnWhatsapp = findViewById(R.id.btnWhatsapp);

        // LinkedIn
        btnLinkedin.setOnClickListener(v -> {
            String url = "https://www.linkedin.com/in/tu-perfil";
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(intent);
        });

        // Llamar
        btnLlamar.setOnClickListener(v -> {
            String telefono = "tel:+56929440400";
            Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse(telefono));
            startActivity(intent);
        });

        // Email
        btnEmail.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("mailto:soporteinformatico327@gmail.com"));
            intent.putExtra(Intent.EXTRA_SUBJECT, "Contacto desde mi app");
            intent.putExtra(Intent.EXTRA_TEXT, "Hola, te escribo desde mi aplicación.");
            startActivity(intent);
        });

        // WhatsApp
        btnWhatsapp.setOnClickListener(v -> {
            String wa = "https://wa.me/56912345678";
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(wa));
            startActivity(intent);
        });
    }
}
