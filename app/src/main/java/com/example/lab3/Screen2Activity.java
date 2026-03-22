package com.example.lab3;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class Screen2Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_screen2);

        TextView recap = findViewById(R.id.recap);
        Button btnRetour = findViewById(R.id.btnRetour);

        // Récupérer les données passées par l'Intent
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String nom = extras.getString("nom");
            String email = extras.getString("email");
            String phone = extras.getString("phone");
            String adresse = extras.getString("adresse");
            String ville = extras.getString("ville");

            StringBuilder content = new StringBuilder();
            content.append(getString(R.string.nom_prenom)).append(" :\n").append(nom).append("\n\n");
            content.append(getString(R.string.email)).append(" :\n").append(email).append("\n\n");
            content.append(getString(R.string.phone)).append(" :\n").append(phone).append("\n\n");
            content.append(getString(R.string.adresse)).append(" :\n").append(adresse).append("\n\n");
            content.append(getString(R.string.ville)).append(" :\n").append(ville);
            
            recap.setText(content.toString());
        }

        btnRetour.setOnClickListener(v -> finish());
    }
}
