package com.example.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import java.util.ArrayList;

// el activité 1: el annuaire ta3 el experts (el filtre + el ListView)
public class MainActivity extends AppCompatActivity {

    private ListView listViewExperts;
    private CheckBox cbDisponibles;

    // el liste el kemla ta3 el experts (ma nbaddluhach) w el adapter elli ya3rodh el liste
    private final ArrayList<Expert> listeComplete = new ArrayList<>();
    private ExpertAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // nforcew el mode clair (fate7) bech el alwen yodhhrou s7a7 7ata ken el telifoun fil mode dark
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // nel9aw el views mel layout activity_main.xml
        listViewExperts = findViewById(R.id.listViewExperts);
        cbDisponibles = findViewById(R.id.cbDisponibles);

        // n7ammlou el experts fil memoire
        chargerExperts();

        // el adapter yetsna3 MARA WA7DA barka, w ya5ou copie ta3 el liste (bech el filtre ma y9ass el liste el asliya)
        adapter = new ExpertAdapter(this, new ArrayList<>(listeComplete));
        listViewExperts.setAdapter(adapter);

        // kif nokochou walla nfas5ou el CheckBox: nfiltrou 3la nafs el adapter (lambda = écriture courte ta3 new ...Listener() {...})
        cbDisponibles.setOnCheckedChangeListener((buttonView, isChecked) -> filtrerExperts(isChecked));

        // kif nenzlou 3la ligne: nefta7ou DetailActivity
        listViewExperts.setOnItemClickListener((parent, view, position, id) -> ouvrirDetail(position));
    }

    // el filtre: ken seulementDisponibles = true nwarriw ken el disponibles, sinon el kol
    private void filtrerExperts(boolean seulementDisponibles) {
        ArrayList<Expert> resultat = new ArrayList<>();
        for (Expert e : listeComplete) {
            if (!seulementDisponibles || e.estDisponible()) {
                resultat.add(e);
            }
        }

        // nbaddlou el ma3lomet fi nafs el adapter (ma na3mlouch new ExpertAdapter)
        adapter.clear();
        adapter.addAll(resultat);
        // nta2akdou elli el ListView yet3awed yersem rou7ha
        adapter.notifyDataSetChanged();
    }

    // Intent explicite: yefta7 DetailActivity w yab3ath kol ma3lomet el expert + el position
    private void ouvrirDetail(int position) {
        // njibou el expert elli fil liste el madhhra (mouch el liste el kemla)
        Expert e = adapter.getItem(position);
        if (e == null) {
            return;
        }

        Intent intent = new Intent(MainActivity.this, DetailActivity.class);
        intent.putExtra(Constantes.MW_EXPERT_NOM, e.getNom());
        intent.putExtra(Constantes.MW_EXPERT_SPECIALITE, e.getSpecialite());
        intent.putExtra(Constantes.MW_EXPERT_TARIF, e.getTarifHoraire());
        intent.putExtra(Constantes.MW_EXPERT_TELEPHONE, e.getTelephone());
        intent.putExtra(Constantes.MW_EXPERT_EMAIL, e.getEmail());
        intent.putExtra(Constantes.MW_EXPERT_LATITUDE, e.getLatitude());
        intent.putExtra(Constantes.MW_EXPERT_LONGITUDE, e.getLongitude());
        intent.putExtra(Constantes.MW_EXPERT_DISPONIBLE, e.estDisponible());
        intent.putExtra(Constantes.MW_EXPERT_ICONE, e.getIconeResId());

        // position + 1 5ater el ListView tebda men 0, w el total = 3add el experts el madhhrin tawa
        intent.putExtra(Constantes.MW_EXPERT_POSITION, position + 1);
        intent.putExtra(Constantes.MW_EXPERT_TOTAL, adapter.getCount());

        startActivity(intent);
    }

    // tchargi 14 expert fil memoire disponibles w mouch disponibles, b tarifet mo5talfin
    private void chargerExperts() {
        listeComplete.add(new Expert("Mohamed Ben Salah", "Réparateur de machine à café", 45,
                "+21620000001", "mohamed.bensalah@example.com", 36.8065, 10.1815, true, R.drawable.ic_cafe));
        listeComplete.add(new Expert("Sami Trabelsi", "Serrurier", 60,
                "+21620000002", "sami.trabelsi@example.com", 36.8782, 10.3247, false, R.drawable.ic_serrurier));
        listeComplete.add(new Expert("Karim Jebali", "Plombier", 40,
                "+21620000003", "karim.jebali@example.com", 36.8665, 10.1647, true, R.drawable.ic_plombier));
        listeComplete.add(new Expert("Anis Mejri", "Réparateur Telecom", 55,
                "+21620000004", "anis.mejri@example.com", 36.7531, 10.2189, true, R.drawable.ic_telecom));
        listeComplete.add(new Expert("Walid Haddad", "Électricien", 70,
                "+21620000005", "walid.haddad@example.com", 36.8092, 10.1403, false, R.drawable.ic_electricien));
        listeComplete.add(new Expert("Houssem Gharbi", "Technicien climatisation", 80,
                "+21620000006", "houssem.gharbi@example.com", 36.8183, 10.3053, true, R.drawable.ic_climatisation));
        listeComplete.add(new Expert("Fares Ayari", "Réparateur TV", 35,
                "+21620000007", "fares.ayari@example.com", 35.8256, 10.6084, false, R.drawable.ic_tv));
        listeComplete.add(new Expert("Slim Bouazizi", "Serrurier", 50,
                "+21620000008", "slim.bouazizi@example.com", 34.7406, 10.7603, false, R.drawable.ic_serrurier));
        listeComplete.add(new Expert("Nizar Khemiri", "Plombier", 65,
                "+21620000009", "nizar.khemiri@example.com", 37.2744, 9.8739, false, R.drawable.ic_plombier));
        listeComplete.add(new Expert("Rim Chaabane", "Réparateur de machine à café", 38,
                "+21620000010", "rim.chaabane@example.com", 36.4561, 10.7376, true, R.drawable.ic_cafe));
        listeComplete.add(new Expert("Yassine Dridi", "Électricien", 48,
                "+21620000011", "yassine.dridi@example.com", 35.7643, 10.8113, true, R.drawable.ic_electricien));
        listeComplete.add(new Expert("Bilel Naceur", "Réparateur Telecom", 42,
                "+21620000012", "bilel.naceur@example.com", 36.4000, 10.6167, false, R.drawable.ic_telecom));
        listeComplete.add(new Expert("Hatem Zouari", "Technicien climatisation", 58,
                "+21620000013", "hatem.zouari@example.com", 35.6781, 10.0963, false, R.drawable.ic_climatisation));
        listeComplete.add(new Expert("Marwa Slimani", "Plombier", 55,
                "+21620000014", "marwa.slimani@example.com", 36.8339, 10.2330, true, R.drawable.ic_plombier));
    }
}