package sn.CodouSene.l2gl.app.model;

import java.util.Objects; // Import indispensable pour Objects.equals

public class Vehicule {
    private String immatriculation;
    private String marque;
    private int km;
    private int prix;
    private boolean enPanne;

    public Vehicule(String immatriculation, String marque, int km, int prix, boolean enPanne) {
        this.immatriculation = immatriculation;
        this.marque = marque;
        this.km = km;
        this.prix = prix;
        this.enPanne = enPanne;
    }

    // Getters
    public String getImmatriculation() { return immatriculation; }
    public String getMarque() { return marque; }
    public int getKm() { return km; }
    public int getPrix() { return prix; }

    public void setEnPanne(boolean enPanne) {
        this.enPanne = enPanne;
    }

    // 2. Le GETTER (indispensable pour c1 = v -> v.isEnPanne())
    public boolean isEnPanne() {
        return enPanne;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vehicule vehicule = (Vehicule) o;
        // Utilisation de java.util.Objects
        return Objects.equals(immatriculation, vehicule.immatriculation);
    }

    @Override
    public int hashCode() {
        // Utilisation de java.util.Objects
        return Objects.hash(immatriculation);
    }
}