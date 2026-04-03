package sn.CodouSene.l2gl.app.app;

import sn.CodouSene.l2gl.app.model.*;
import sn.CodouSene.l2gl.app.service.ParcAutoService;
import sn.CodouSene.l2gl.app.service.Entretien;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        ParcAutoService service = new ParcAutoService();

        // Données de test
        List<Vehicule> flotte = new ArrayList<>(Arrays.asList(
                new Vehicule("DK-101-AA", "Toyota", 50000, 15000, false),
                new Vehicule("TH-202-BB", "Peugeot", 120000, 8000, true),
                new Vehicule("SL-303-CC", "Mercedes", 10000, 45000, false),
                new Vehicule("LG-404-DD", "Renault", 250000, 3000, false)
        ));

        // --- 1. FILTRAGE ---
        System.out.println("--- 1. Véhicules en bon état ---");
        CritereVehicule<Vehicule> c1 = v -> !v.isEnPanne();
        List<Vehicule> dispos = service.filtrerVehicules(flotte, c1);
        dispos.forEach(v -> System.out.println(v.getImmatriculation() + " (" + v.getMarque() + ")"));

        // --- 2. TRANSFORMATION ---
        System.out.println("\n--- 2. Liste des immatriculations ---");
        TransformateurVehicule<Vehicule, String> t7 = v -> v.getImmatriculation();
        List<String> immats = service.mapperVehicules(flotte, t7);
        immats.forEach(System.out::println);

        // --- 3. TRI ---
        System.out.println("\n--- 3. Tri du parc par Kilométrage ---");
        ComparateurVehicule<Vehicule> d13 = (v1, v2) -> Integer.compare(v1.getKm(), v2.getKm());
        service.trierVehicules(flotte, d13);
        flotte.forEach(v -> System.out.println(v.getKm() + " km -> " + v.getMarque()));

        // --- 4. ACTION (Correction des setters) ---
        System.out.println("\n--- 4. Mise à jour du parc (Action) ---");
        ActionVehicule<Vehicule> a10 = v -> v.setEnPanne(true); // Correction : appel du setter
        service.appliquerSurVehicules(flotte, a10);
        System.out.println("Tous les véhicules sont maintenant en maintenance.");

        // --- 5. DÉMO UNICITÉ (DOUBLONS) ---
        System.out.println("\n--- 5. Test Unicité (Doublons) ---");
        // Note : On utilise l'instance 'service' déjà créée plus haut
        Vehicule v1 = new Vehicule("AA-123-XX", "Renault Clio", 50000, 12000, false);
        Vehicule v2 = new Vehicule("AA-123-XX", "Renault Clio (Copie)", 50000, 12000, false);

        service.ajouterVehicule(v1);
        service.ajouterVehicule(v2); // Bloqué par le contrôle interne du service

        Set<Vehicule> uniques = service.vehiculesUniques();
        System.out.println("Tentative d'ajout de 2 véhicules avec la même plaque 'AA-123-XX'...");
        System.out.println("Nombre de véhicules uniques enregistrés : " + uniques.size());


        Entretien e1 = new Entretien("Vidange", 1500000.0);
        Entretien e2 = new Entretien("Changement Pneus", 300000.0);

        service.ajouterEntretien(101L, e1);
        service.ajouterEntretien(101L, e2);


        List<Entretien> historique = service.getEntretiens(101L);

        System.out.println("Nombre d'entretiens pour le véhicule 101 : " + historique.size());

        service.getTop3Kilometrage().forEach(v ->
                System.out.println(v.getMarque() + " : " + v.getKm() + " km")
        );

        System.out.printf("Kilométrage moyen : %.2f km\n", service.calculerKmMoyen());

        System.out.println("\nRépartition par état (true = en panne) :");
        service.compterParEtat().forEach((etat, nombre) ->
                System.out.println("- " + (etat ? "En panne" : "Disponible") + " : " + nombre)
        );

        service.calculerCoutsParVehicule().forEach((id, total) ->
                System.out.println("Véhicule #" + id + " : " + total + " fcfa")
        );
    }


}