package org.yourcompany.yourproject;

public class client {
    
    String dni;
    String nom;
    String pin;
    int intentsFallits;
    boolean bloquejat;


    public String getDni() {
        return dni;
    }
    public void setDni(String dni) {
        this.dni = dni;
    }
    public client(String dni, String nom, String pin) {
        this.dni = dni;
        this.nom = nom;
        this.pin = pin;
    }
    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public String getPin() {
        return pin;
    }
    public void setPin(String pin) {

        if(pin.length()!=4 ){}
        this.pin = pin;
    }
    public int getIntentsFallits() {
        return intentsFallits;
    }
    public void setIntentsFallits(int intentsFallits) {
        this.intentsFallits = intentsFallits;
    }
    public boolean isBloquejat() {
        return bloquejat;
    }
    public void setBloquejat(boolean bloquejat) {
        this.bloquejat = bloquejat;
    }


}

