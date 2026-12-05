package com.example.sosintervention;

import android.content.Context;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import java.util.ArrayList;

// el adapter el personnalisé: lazem yorthi men ArrayAdapter<Expert> (chart ta3 el prof)
public class ExpertAdapter extends ArrayAdapter<Expert> {

    // el constructeur: n3adiw el context w el liste ta3 el experts lil classe el omm (super)
    public ExpertAdapter(@NonNull Context context, @NonNull ArrayList<Expert> experts) {
        super(context, 0, experts);
    }

    // getView tet3ayet mara lel kol ligne elli tadhhar fil ListView
    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {

        // ken el ligne mazelt ma tsna3etch (null) n3amrou el layout item_expert.xml
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_expert, parent, false);
        }

        // njibou el expert elli fil position hedhi
        Expert expert = getItem(position);

        // nel9aw el views mel layout
        ImageView ivIcone = convertView.findViewById(R.id.ivIcone);
        TextView tvNom = convertView.findViewById(R.id.tvNom);
        TextView tvSpecialite = convertView.findViewById(R.id.tvSpecialite);
        TextView tvTarif = convertView.findViewById(R.id.tvTarif);
        View vDispo = convertView.findViewById(R.id.vDispo);

        if (expert != null) {
            // n3abiw el ma3lomet ta3 el expert fil views
            ivIcone.setImageResource(expert.getIconeResId());
            tvNom.setText(expert.getNom());
            tvSpecialite.setText(expert.getSpecialite());
            tvTarif.setText(Expert.formaterTarif(expert.getTarifHoraire()));

            // el pastille: khadhra ken disponible, 7amra ken mouch disponible
            if (expert.estDisponible()) {
                vDispo.setBackgroundResource(R.drawable.pastille_verte);
            } else {
                vDispo.setBackgroundResource(R.drawable.pastille_rouge);
            }

            // el 9a3ida: mouch disponible W tarif akber men 50 (strictement)
            boolean styleSpecial = !expert.estDisponible() && expert.getTarifHoraire() > 50;

            if (styleSpecial) {
                // fond gris fat7, tarif 7amra w m5attat
                convertView.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.fond_gris));
                tvTarif.setTextColor(ContextCompat.getColor(getContext(), R.color.rouge));
                tvTarif.setPaintFlags(tvTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
            } else {
                // lazem nraj3ou el style el 3adi, 5ater Android ya3awed yesta3mel nafs el ligne (recyclage)
                convertView.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.fond_normal));
                tvTarif.setTextColor(ContextCompat.getColor(getContext(), R.color.tarif_normal));
                tvTarif.setPaintFlags(tvTarif.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
            }
        }

        // narj3ou el ligne jehza lil affichage
        return convertView;
    }
}