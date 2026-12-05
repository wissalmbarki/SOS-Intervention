package com.example.sosintervention;

// hedhi classe "Expert" (el model): kol expert 3andou el ma3lomet hethom
public class Expert {

    private String nom;             // esm el expert
    private String specialite;      // el ta5assos te3ou
    private double tarifHoraire;    // el soum fil sa3a bel DT
    private String telephone;       // numero el telifoun
    private String email;           // el adresse email
    private double latitude;        // 5at el 3ardh (GPS)
    private double longitude;       // 5at el toul (GPS)
    private boolean estDisponible;  // true ken disponible, false ken mouch disponible
    private int iconeResId;         // id ta3 el sora fil drawable (R.drawable.xxx)

    // el constructeur: ya5ou el ma3lomet lkol w y7ottha fil attributs
    public Expert(String nom, String specialite, double tarifHoraire, String telephone,
                  String email, double latitude, double longitude,
                  boolean estDisponible, int iconeResId) {
        this.nom = nom;
        this.specialite = specialite;
        this.tarifHoraire = tarifHoraire;
        this.telephone = telephone;
        this.email = email;
        this.latitude = latitude;
        this.longitude = longitude;
        this.estDisponible = estDisponible;
        this.iconeResId = iconeResId;
    }

    // les getters: bech najmou na9raw el ma3lomet men barra el classe
    public String getNom() {
        return nom;
    }

    public String getSpecialite() {
        return specialite;
    }

    public double getTarifHoraire() {
        return tarifHoraire;
    }

    public String getTelephone() {
        return telephone;
    }

    public String getEmail() {
        return email;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public boolean estDisponible() {
        return estDisponible;
    }

    public int getIconeResId() {
        return iconeResId;
    }

    // tzid "DT/h" lil tarif: ken 45.0 yarja3 "45 DT/h" w ken 45.5 yarja3 "45.5 DT/h"
    public static String formaterTarif(double tarif) {
        if (tarif == (long) tarif) {
            return (long) tarif + " DT/h";
        }
        return tarif + " DT/h";
    }
}