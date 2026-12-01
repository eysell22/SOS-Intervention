package com.example.sosintervention;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class ExpertAdapter extends ArrayAdapter<Expert> {

    // el constructeur: ye5dh el context wel lista mta3 les experts
    public ExpertAdapter(Context context, ArrayList<Expert> liste) {
        super(context, 0, liste);
    }

    // el méthode hedhi Android y3ayetlha kol ma y7ot ligne f lista
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        // ken el ligne jdida (null), nsna3ouha mel fichier item_expert.xml
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_expert, parent, false);
        }

        // njibou el expert mta3 el ligne hedhi (position = noumrou f lista)
        Expert expert = getItem(position);

        // norbtou el composants eli fel item_expert.xml
        ImageView ivIcone = convertView.findViewById(R.id.ivIcone);
        TextView tvNom = convertView.findViewById(R.id.tvNom);
        TextView tvSpecialite = convertView.findViewById(R.id.tvSpecialite);
        TextView tvTarif = convertView.findViewById(R.id.tvTarif);
        View vDispo = convertView.findViewById(R.id.vDispo);

        // n3ammrou el ligne bel ma3loumat mta3 l'expert
        ivIcone.setImageResource(expert.getIconeResId());
        tvNom.setText(expert.getNom());
        tvSpecialite.setText(expert.getSpecialite());
        tvTarif.setText(expert.getTarifHoraire() + " DT/h");

        // pastille 5adhra ken mawjoud, 7amra ken ma3andouch wa9t
        if (expert.isEstDisponible()) {
            vDispo.setBackgroundResource(R.drawable.pastille_verte);
        } else {
            vDispo.setBackgroundResource(R.drawable.pastille_rouge);
        }

        // nraj3ou el style l 3adi 9bal, khater Android y3awed yesta3mel nafs el lignes f scroll
        convertView.setBackgroundColor(Color.TRANSPARENT);
        tvTarif.setTextColor(Color.BLACK);
        tvTarif.setPaintFlags(tvTarif.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);

        // ken el expert ma3andouch wa9t W soumou akther men 50:
        // ligne grise + tarif 7amra w mchatba
        if (!expert.isEstDisponible() && expert.getTarifHoraire() > 50) {
            convertView.setBackgroundColor(Color.LTGRAY);
            tvTarif.setTextColor(Color.RED);
            tvTarif.setPaintFlags(tvTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        }

        return convertView;
    }
}