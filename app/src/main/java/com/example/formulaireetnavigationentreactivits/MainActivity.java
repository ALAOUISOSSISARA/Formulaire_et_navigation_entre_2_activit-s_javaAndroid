package com.example.formulaireetnavigationentreactivits;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Champs formulaire
    private EditText etNom, etEmail, etPhone, etAdresse, etVille;

    // Bouton envoyer
    private Button btnEnvoyer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Liaison XML -> Java
        etNom = findViewById(R.id.nom);
        etEmail = findViewById(R.id.email);
        etPhone = findViewById(R.id.phone);
        etAdresse = findViewById(R.id.adresse);
        etVille = findViewById(R.id.ville);

        btnEnvoyer = findViewById(R.id.btnEnvoyer);

        // Click bouton envoyer
        btnEnvoyer.setOnClickListener(v -> envoyerFormulaire());
    }

    private void envoyerFormulaire() {

        // Récupérer valeurs
        String nom = etNom.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String adresse = etAdresse.getText().toString().trim();
        String ville = etVille.getText().toString().trim();

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Email invalide , Veuillez ressayer ");
            etEmail.requestFocus();
            return;
        }

        // Validation
        if (nom.isEmpty()) {
            etNom.setError("Entrer votre nom");
            etNom.requestFocus();
            return;
        }

        if (email.isEmpty()) {
            etEmail.setError("Entrer votre email");
            etEmail.requestFocus();
            return;
        }

        // Intent vers écran 2
        Intent intent = new Intent(MainActivity.this, Screen2Activity.class);

        // Passer données
        intent.putExtra("nom", nom);
        intent.putExtra("email", email);
        intent.putExtra("phone", phone);
        intent.putExtra("adresse", adresse);
        intent.putExtra("ville", ville);

        // Ouvrir écran 2
        startActivity(intent);
    }
}