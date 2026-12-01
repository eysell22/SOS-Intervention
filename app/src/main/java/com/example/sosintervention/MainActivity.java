package com.example.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    // l lista l kemla mta3 les experts (ma tetbaddelch)
    private ArrayList<Expert> tousLesExperts = new ArrayList<>();

    // l lista eli todhher fl écran (tetbaddel 7asb el filtre)
    private ArrayList<Expert> expertsAffiches = new ArrayList<>();

    // l adapter na3mlouh mara w7da barka
    private ExpertAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // norbtou les composants eli fl activity_main.xml
        CheckBox cbDispo = findViewById(R.id.cbDispo);
        ListView listView = findViewById(R.id.listView);

        // n3amrou l lista el kol bel 12 experts
        chargerExperts();

        // mellowl nokhdhou l lista kemla
        expertsAffiches.addAll(tousLesExperts);

        // na3mlou l adapter mara w7da w norbtouh bel ListView
        adapter = new ExpertAdapter(this, expertsAffiches);
        listView.setAdapter(adapter);

        // kif el utilisateur yenzel 3ala ligne fl liste
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                // njibou el expert eli enzelna 3lih men l lista eli todhher
                Expert e = expertsAffiches.get(position);

                // intent explicite: men MainActivity l DetailActivity
                Intent i = new Intent(MainActivity.this, DetailActivity.class);

                // nab3thou ma3loumat el expert (el clé b initiales mte3ek: ES = Eya Sellini)
                i.putExtra("ES_EXPERT_NOM", e.getNom());
                i.putExtra("ES_EXPERT_SPECIALITE", e.getSpecialite());
                i.putExtra("ES_EXPERT_TARIF", e.getTarifHoraire());
                i.putExtra("ES_EXPERT_TEL", e.getTelephone());
                i.putExtra("ES_EXPERT_EMAIL", e.getEmail());
                i.putExtra("ES_EXPERT_LAT", e.getLatitude());
                i.putExtra("ES_EXPERT_LON", e.getLongitude());
                i.putExtra("ES_EXPERT_DISPO", e.isEstDisponible());
                i.putExtra("ES_EXPERT_ICONE", e.getIconeResId());

                // rang el expert fl lista eli todhher (position tebda men 0 donc +1)
                i.putExtra("ES_EXPERT_POSITION", position + 1);
                i.putExtra("ES_EXPERT_TOTAL", expertsAffiches.size());

                startActivity(i);
            }
        });

        // kif el utilisateur yconchi wala yfaskh el CheckBox
        cbDispo.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                // nfar8ou l lista eli todhher (nafs l'objet, ma na3mlouch new)
                expertsAffiches.clear();

                // ken el checkbox mch coché, nzidou les experts el kol
                // sinon nzidou ken eli mawjoudin ma3neha dispo=true
                for (Expert e : tousLesExperts) {
                    if (!isChecked || e.isEstDisponible()) {
                        expertsAffiches.add(e);
                    }
                }

                // n9olou l adapter eli l lista tbaddlet bech ynadhem men jdid
                adapter.notifyDataSetChanged();
            }
        });
    }

    // el méthode eli t3ammer el lista b 12 experts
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

        // --- eli ma3andhomch wa9t ama soum 5edmethom 50 wala a9all ---
        tousLesExperts.add(new Expert("Mouna Jlassi", "Reparateur machine a cafe", 30, "99000111", "mouna@gmail.com", 36.8499, 10.2750, false, R.drawable.ic_cafe));
        tousLesExperts.add(new Expert("Hichem Ayari", "Serrurier", 50, "20123456", "hichem@gmail.com", 37.2746, 9.8690, false, R.drawable.ic_serrurier)); // 50 9ad9ad => ma todhhorch gris
        tousLesExperts.add(new Expert("Ines Khelifi", "Climatisation", 48, "58234567", "ines@gmail.com", 36.7531, 10.2189, false, R.drawable.ic_clim));
    }
}