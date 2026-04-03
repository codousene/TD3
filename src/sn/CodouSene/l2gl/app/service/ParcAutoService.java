package sn.CodouSene.l2gl.app.service;

import sn.CodouSene.l2gl.app.model.*;

import java.util.stream.Collectors;
import java.util.Comparator;
import java.util.*;

public class ParcAutoService {

    private List<Vehicule> vehicules = new ArrayList<>();
    private Map<String, Vehicule> indexParImmat = new HashMap<>();
    private Map<Long, List<Entretien>> entretiensParVehiculeId= new HashMap<>();


    public void ajouterVehicule(Vehicule v) {
        if (v != null && !indexParImmat.containsKey(v.getImmatriculation())) {
            vehicules.add(v);
            indexParImmat.put(v.getImmatriculation(), v);
        }
    }

    public void supprimerVehicule(String immat) {
        Vehicule v = indexParImmat.remove(immat);
        if (v != null) {
            vehicules.remove(v);
        }
    }

    public Vehicule rechercher(String immat) {
        return indexParImmat.get(immat);
    }
    public void ajouterEntretien(Long vehiculeId, Entretien e){
        if (e != null) {
            // Si la liste n'existe pas pour cet ID, on la crée (ArrayList),
            // puis on ajoute l'entretien.
            entretiensParVehiculeId
                    .computeIfAbsent(vehiculeId, k -> new ArrayList<>())
                    .add(e);
        }
    }


    public List<Vehicule> filtrerVehicules(List<Vehicule> src, CritereVehicule<Vehicule> regle) {
        List<Vehicule> resultat = new ArrayList<>();
        for (Vehicule v : src) {
            if (regle.tester(v)) resultat.add(v);
        }
        return resultat;
    }

    public List<String> mapperVehicules(List<Vehicule> src, TransformateurVehicule<Vehicule, String> f) {
        List<String> resultat = new ArrayList<>();
        for (Vehicule v : src) {
            resultat.add(f.transformer(v));
        }
        return resultat;
    }

    public void appliquerSurVehicules(List<Vehicule> src, ActionVehicule<Vehicule> action) {
        for (Vehicule v : src) {
            action.executer(v);
        }
    }

    public void trierVehicules(List<Vehicule> src, ComparateurVehicule<Vehicule> cmp) {
        src.sort((v1, v2) -> cmp.comparer(v1, v2));
    }

    public Set<Vehicule> vehiculesUniques() {
        return new HashSet<>(this.vehicules);
    }
    public List<Entretien> getEntretiens(Long vehiculeId) {
        return entretiensParVehiculeId.getOrDefault(vehiculeId, new ArrayList<>());
    }
    public List<Vehicule> getVehiculesDisponibles() {
        return vehicules.stream()
                .filter(v -> !v.isEnPanne())
                .collect(Collectors.toList());
    }

    public List<String> getImmatriculationsTriees() {
        return vehicules.stream()
                .map(Vehicule::getImmatriculation) // v -> v.getImmatriculation()
                .sorted()
                .collect(Collectors.toList());
    }

    public List<Vehicule> getTop3Kilometrage() {
        return vehicules.stream()
                .sorted(Comparator.comparingInt(Vehicule::getKm).reversed())
                .limit(3)
                .collect(Collectors.toList());
    }
    public double calculerKmMoyen() {
        return vehicules.stream()
                .mapToInt(Vehicule::getKm)
                .average()           // Retourne un OptionalDouble
                .orElse(0.0);        // Sécurité si la liste est vide
    }

    public Map<Boolean, Long> compterParEtat() {
        return vehicules.stream()
                .collect(Collectors.groupingBy(
                        Vehicule::isEnPanne,
                        Collectors.counting()
                ));
    }
    public Map<Long, Double> calculerCoutsParVehicule() {
        return entretiensParVehiculeId.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        e -> e.getValue().stream()
                                .mapToDouble(Entretien::getPrix)
                                .sum()
                ));
    }
}



