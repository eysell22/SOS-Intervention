package com.example.sosintervention;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;   // bech nesta3mlou ArrayList

public class MainActivity extends AppCompatActivity {

    //l lista l kemla mta3 les experts
    private ArrayList<Expert> tousLesExperts = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        chargerExperts();   // n3amrou l lista
    }

   //el méthode eli t3ammer el lista b 12 experts
    private void chargerExperts() {
        // Expert(nom, specialite, tarif, tel, email, latitude, longitude, disponible, icone)

        // les experts el mawjoudin
        tousLesExperts.add(new Expert("Ahmed Ben Salah", "Plombier", 40, "20123456", "ahmed@gmail.com", 37.2744, 9.8739, true, R.drawable.ic_plombier));
        tousLesExperts.add(new Expert("Karim Mejri", "Electricien", 55, "55654321", "karim@gmail.com", 35.8256, 10.6084, true, R.drawable.ic_electricien));
        tousLesExperts.add(new Expert("Walid Hamdi", "Reparateur Telecom", 45, "22333421", "walid@gmail.com", 34.7406, 10.7603, true, R.drawable.ic_telecom));
        tousLesExperts.add(new Expert("Rim Bouzid", "Plombier", 35, "53444676", "rim@gmail.com", 36.8665, 10.1647, true, R.drawable.ic_plombier));
        tousLesExperts.add(new Expert("Salma Dridi", "Reparateur machine a cafe", 45, "25456566", "salma@gmail.com", 33.8815, 10.0982, true, R.drawable.ic_cafe));
        tousLesExperts.add(new Expert("Anis Chebbi", "Reparateur Telecom", 80, "95666777", "anis@gmail.com", 36.8782, 10.3247, true, R.drawable.ic_telecom));

        // --- eli ma 3andhomch wa9t w 7a9 5edmethom akther men 50 (ligne grise + tarif 7amra w mchatba) ---
        tousLesExperts.add(new Expert("Sami Trabelsi", "Serrurier", 65, "26777888", "sami@gmail.com", 36.8065, 10.1815, false, R.drawable.ic_serrurier));
        tousLesExperts.add(new Expert("Nadia Gharbi", "Climatisation", 70, "27888999", "nadia@gmail.com", 36.4513, 10.7357, false, R.drawable.ic_clim));
        tousLesExperts.add(new Expert("Mehdi Karoui", "Electricien", 60, "28999000", "mehdi@gmail.com", 35.7643, 10.8113, false, R.drawable.ic_electricien));

        // --- eli ma3andhomch wa9t ama soum 5edmethom 50 wala a9all  ---
        tousLesExperts.add(new Expert("Mouna Jlassi", "Reparateur machine a cafe", 30, "99000111", "mouna@gmail.com", 36.8499, 10.2750, false, R.drawable.ic_cafe));
        tousLesExperts.add(new Expert("Hichem Ayari", "Serrurier", 50, "20123456", "hichem@gmail.com", 37.2746, 9.8690, false, R.drawable.ic_serrurier)); // 50 9ad9ad=> ma todhhorch gris
        tousLesExperts.add(new Expert("Ines Khelifi", "Climatisation", 48, "58234567", "ines@gmail.com", 36.7531, 10.2189, false, R.drawable.ic_clim));
    }
}