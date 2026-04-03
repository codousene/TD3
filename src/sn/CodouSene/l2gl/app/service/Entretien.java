package sn.CodouSene.l2gl.app.service;


    public class Entretien {
        private String type; // ex: "Vidange", "Pneus"
        private double prix;

        public Entretien(String type, double prix) {
            this.type = type;
            this.prix = prix;
        }

        // Getters
        public String getType() { return type; }
        public double getPrix() { return prix; }

        @Override
        public String toString() {
            return type + " (" + prix + "€)";
        }
    }
