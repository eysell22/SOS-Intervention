package com.example.sosintervention;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    // ma3loumet l'expert (n7ottouhom houni bech nesta3mlouhom fil boutons)
    private String nom, specialite, telephone, email;
    private double latitude, longitude;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // njibou el Intent eli 7al el activité hedhi
        Intent i = getIntent();

        // na9raw el ma3loumet bel clés nafshom eli b3athnehom fil MainActivity
        nom = i.getStringExtra("ES_EXPERT_NOM");
        specialite = i.getStringExtra("ES_EXPERT_SPECIALITE");
        double tarif = i.getDoubleExtra("ES_EXPERT_TARIF", 0);
        telephone = i.getStringExtra("ES_EXPERT_TEL");
        email = i.getStringExtra("ES_EXPERT_EMAIL");
        latitude = i.getDoubleExtra("ES_EXPERT_LAT", 0);
        longitude = i.getDoubleExtra("ES_EXPERT_LON", 0);
        boolean dispo = i.getBooleanExtra("ES_EXPERT_DISPO", false);
        int icone = i.getIntExtra("ES_EXPERT_ICONE", 0);
        int position = i.getIntExtra("ES_EXPERT_POSITION", 0);
        int total = i.getIntExtra("ES_EXPERT_TOTAL", 0);

        // norbtou les composants eli fel activity_detail.xml
        ImageView ivIcone = findViewById(R.id.ivIcone);
        TextView tvNom = findViewById(R.id.tvNom);
        TextView tvSpecialite = findViewById(R.id.tvSpecialite);
        TextView tvRang = findViewById(R.id.tvRang);
        TextView tvTarif = findViewById(R.id.tvTarif);
        TextView tvTel = findViewById(R.id.tvTel);
        TextView tvEmail = findViewById(R.id.tvEmail);
        TextView tvDispo = findViewById(R.id.tvDispo);
        Button btnAppeler = findViewById(R.id.btnAppeler);
        Button btnLocaliser = findViewById(R.id.btnLocaliser);
        Button btnDevis = findViewById(R.id.btnDevis);

        // n3ammrou l'écran bel ma3loumet
        ivIcone.setImageResource(icone);
        tvNom.setText(nom);
        tvSpecialite.setText(specialite);
        tvRang.setText("Intervenant n°" + position + " sur " + total);
        tvTarif.setText("Tarif : " + tarif + " DT/h");
        tvTel.setText("Tel : " + telephone);
        tvEmail.setText("Email : " + email);
        if (dispo) {
            tvDispo.setText("Disponible");
        } else {
            tvDispo.setText("Indisponible");
        }

        // bouton Appeler: y7el el composeur b noumrou
        btnAppeler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent appel = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + telephone));
                lancer(appel);
            }
        });

        // bouton Localiser: y7el el carte 3ala coordonnées mta3 el expert
        btnLocaliser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Uri geo = Uri.parse("geo:" + latitude + "," + longitude
                        + "?q=" + latitude + "," + longitude);
                Intent carte = new Intent(Intent.ACTION_VIEW, geo);
                lancer(carte);
            }
        });

        // bouton Devis: y7el el mail bel destinataire, objet w message
        btnDevis.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent mail = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:"));
                mail.putExtra(Intent.EXTRA_EMAIL, new String[]{email});
                mail.putExtra(Intent.EXTRA_SUBJECT, "Demande de devis - " + specialite);
                // el msg youfa b esm w la9ab mte3i (signature obligatoire)
                mail.putExtra(Intent.EXTRA_TEXT,
                        "Bonjour " + nom + ",\n\n"
                                + "Je souhaite avoir un devis pour une intervention ("
                                + specialite + ").\n\n"
                                + "Cordialement,\nEya Sellini");
                lancer(mail);
            }
        });
    }

    // el méthode hedhi tet2akked ken famma application tnajjem tkhdem el Intent 9bal ma nlansiwh
    private void lancer(Intent intent) {
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this,
                    "Impossible de réaliser cette action : aucune application compatible",
                    Toast.LENGTH_SHORT).show();
        }
    }
}