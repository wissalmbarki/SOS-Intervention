package com.example.sosintervention;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

// el activité 2: el fiche d'intervention (el profil el kamel ta3 el expert)
public class DetailActivity extends AppCompatActivity {

    // el ma3lomet elli bech nesta3mlouhom fil 3 boutons
    private String nom;
    private String specialite;
    private String telephone;
    private String email;
    private double latitude;
    private double longitude;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // njibou el Intent elli fta7 el activité hedhi (jey men MainActivity)
        Intent intent = getIntent();

        // na9raw el extras b nafs el cles elli 7attinehom fil MainActivity
        nom = intent.getStringExtra(Constantes.MW_EXPERT_NOM);
        specialite = intent.getStringExtra(Constantes.MW_EXPERT_SPECIALITE);
        double tarif = intent.getDoubleExtra(Constantes.MW_EXPERT_TARIF, 0);
        telephone = intent.getStringExtra(Constantes.MW_EXPERT_TELEPHONE);
        email = intent.getStringExtra(Constantes.MW_EXPERT_EMAIL);
        latitude = intent.getDoubleExtra(Constantes.MW_EXPERT_LATITUDE, 0);
        longitude = intent.getDoubleExtra(Constantes.MW_EXPERT_LONGITUDE, 0);
        boolean disponible = intent.getBooleanExtra(Constantes.MW_EXPERT_DISPONIBLE, false);
        int icone = intent.getIntExtra(Constantes.MW_EXPERT_ICONE, 0);
        int position = intent.getIntExtra(Constantes.MW_EXPERT_POSITION, 0);
        int total = intent.getIntExtra(Constantes.MW_EXPERT_TOTAL, 0);

        // nel9aw el views mel layout activity_detail.xml
        TextView tvRang = findViewById(R.id.tvRang);
        ImageView ivIcone = findViewById(R.id.ivIcone);
        TextView tvNom = findViewById(R.id.tvNom);
        TextView tvSpecialite = findViewById(R.id.tvSpecialite);
        TextView tvDisponibilite = findViewById(R.id.tvDisponibilite);
        TextView tvTarif = findViewById(R.id.tvTarif);
        TextView tvTelephone = findViewById(R.id.tvTelephone);
        TextView tvEmail = findViewById(R.id.tvEmail);
        Button btnAppeler = findViewById(R.id.btnAppeler);
        Button btnLocaliser = findViewById(R.id.btnLocaliser);
        Button btnDevis = findViewById(R.id.btnDevis);
        Button btnRetour = findViewById(R.id.btnRetour);

        // n3abiw el ecran bel ma3lomet
        tvRang.setText("Intervenant n°" + position + " sur " + total);
        ivIcone.setImageResource(icone);
        tvNom.setText(nom);
        tvSpecialite.setText(specialite);
        tvTarif.setText(Expert.formaterTarif(tarif));
        tvTelephone.setText("Téléphone : " + telephone);
        tvEmail.setText("Email : " + email);

        // el disponibilité: khadhra ken disponible, 7amra ken le
        if (disponible) {
            tvDisponibilite.setText("Disponible");
            tvDisponibilite.setTextColor(ContextCompat.getColor(this, R.color.vert));
        } else {
            tvDisponibilite.setText("Indisponible");
            tvDisponibilite.setTextColor(ContextCompat.getColor(this, R.color.rouge));
        }

        // kol bouton ya3mel action (lambda = écriture courte ta3 new View.OnClickListener() {...})
        btnAppeler.setOnClickListener(v -> appeler());
        btnLocaliser.setOnClickListener(v -> localiser());
        btnDevis.setOnClickListener(v -> demanderDevis());

        // finish() ysakker el activité w yarja3 lil MainActivity
        btnRetour.setOnClickListener(v -> finish());
    }

    // Action 1: ye7ell el composeur téléphonique b numro el expert
    private void appeler() {
        Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + telephone));
        lancerAction(intent, "Impossible d'appeler : aucune application de téléphone n'est installée.");
    }

    // Action 2: ye7ell el carte (Maps) 3la coordonnées GPS ta3 el expert
    private void localiser() {
        Uri uriGeo = Uri.parse("geo:" + latitude + "," + longitude
                + "?q=" + latitude + "," + longitude + "(" + Uri.encode(nom) + ")");
        Intent intent = new Intent(Intent.ACTION_VIEW, uriGeo);
        lancerAction(intent, "Impossible de localiser : aucune application de cartographie n'est installée.");
    }

    // Action 3: ye7ell el messagerie mail bel destinataire, el objet w el message m3amer
    private void demanderDevis() {
        String objet = "Demande de devis - " + specialite;

        // el message lazem yetkamel bel imda2 (esm w la9eb) fil a5er
        String message = "Bonjour " + nom + ",\n\n"
                + "Je souhaite obtenir un devis pour une intervention (" + specialite + ").\n"
                + "Pouvez-vous me contacter dès que possible ?\n\n"
                + "Cordialement,\n"
                + Constantes.SIGNATURE;

        // ACTION_SENDTO + mailto: => ma ye7el ken les applications mail
        Intent intent = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:" + email));
        intent.putExtra(Intent.EXTRA_SUBJECT, objet);
        intent.putExtra(Intent.EXTRA_TEXT, message);
        lancerAction(intent, "Impossible d'envoyer un message : aucune application de messagerie n'est installée.");
    }

    // el fonction elli tsa3ed 3la sécurisation: tchouf ken famma application tnajem te5dem el Intent
    // 9bal ma nsta3mlou startActivity(), sinon n'affichiw Toast
    private void lancerAction(Intent intent, String messageErreur) {
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, messageErreur, Toast.LENGTH_LONG).show();
        }
    }
}