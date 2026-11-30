package com.example.sosintervention;

public class Expert {

    // houni les informations mta3 kol expert
    private String nom;   //esm l'expert
    private String specialite;    //ekhtisas mte3ou
    private double tarifHoraire;   // 5lasou f se3a bel DT
    private String telephone;       //noumrou talifounou
    private String email;           //mail mte3ou
    private double latitude;        //5at el 3ardh
    private double longitude;       //5att el toul
    private boolean estDisponible;  //ken true= dispo  ken false= indispo
    private int iconeResId;        // noumrou taswirt l'icone

    // el constructeur: ya5dh el valeurs w y7ottha fel objet
    public Expert(String nom, String specialite, double tarifHoraire,
                  String telephone, String email, double latitude,
                  double longitude, boolean estDisponible, int iconeResId) {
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

    // getters: bach n9raw el valeur mel classe lo5ra
    public String getNom() { return nom; }
    public String getSpecialite() { return specialite; }
    public double getTarifHoraire() { return tarifHoraire; }
    public String getTelephone() { return telephone; }
    public String getEmail() { return email; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public boolean isEstDisponible() { return estDisponible; }
    public int getIconeResId() { return iconeResId; }
}