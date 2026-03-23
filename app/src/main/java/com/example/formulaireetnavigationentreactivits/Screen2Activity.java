package com.example.formulaireetnavigationentreactivits;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Screen2Activity extends AppCompatActivity {

    private TextView txtNom, txtEmail, txtPhone, txtAdresse, txtVille;
    private Button btnRetour;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_screen2);

        // Liaison XML -> Java
        txtNom = findViewById(R.id.txtNom);
        txtEmail = findViewById(R.id.txtEmail);
        txtPhone = findViewById(R.id.txtPhone);
        txtAdresse = findViewById(R.id.txtAdresse);
        txtVille = findViewById(R.id.txtVille);

        btnRetour = findViewById(R.id.btnRetour);

        // Récupérer intent
        Intent intent = getIntent();

        // récupérer données
        String nom = intent.getStringExtra("nom");
        String email = intent.getStringExtra("email");
        String phone = intent.getStringExtra("phone");
        String adresse = intent.getStringExtra("adresse");
        String ville = intent.getStringExtra("ville");

        // afficher données
        txtNom.setText("Nom : " + safe(nom));
        txtEmail.setText("Email : " + safe(email));
        txtPhone.setText("Téléphone : " + safe(phone));
        txtAdresse.setText("Adresse : " + safe(adresse));
        txtVille.setText("Ville : " + safe(ville));

        // bouton retour
        btnRetour.setOnClickListener(v -> finish());
    }


    private String safe(String s){
        return (s == null || s.trim().isEmpty()) ? "—" : s.trim();
    }
}