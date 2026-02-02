package models;

import java.time.LocalDateTime;

public class ReservationVol extends ReservationTransport {
    private static final double TARIF_BASE_KM = 150.0; // FCFA par km
    private String compagnieAerienne;
    private String classeVol; // ECONOMIQUE, AFFAIRES, PREMIERE
    
    public ReservationVol(int id, Client client, LocalDateTime dateDebut, 
                         LocalDateTime dateFin, String villeDepart, String villeArrivee,
                         int nombrePlaces, String numeroVol, String compagnieAerienne,
                         String classeVol) {
        super(id, client, dateDebut, dateFin, villeDepart, villeArrivee, 
              nombrePlaces, numeroVol);
        this.compagnieAerienne = compagnieAerienne;
        this.classeVol = classeVol;
        this.montantTotal = calculerMontant();
    }
    
    @Override
    protected double getTarifUnitaire() {
        double tarif = calculerDistance() * TARIF_BASE_KM;
        
        // Majoration selon la classe
        switch (classeVol.toUpperCase()) {
            case "AFFAIRES":
                tarif *= 2.0;
                break;
            case "PREMIERE":
                tarif *= 3.5;
                break;
            default: // ECONOMIQUE
                tarif *= 1.0;
        }
        
        return tarif;
    }
    
    @Override
    public double calculerMontant() {
        double montant = getTarifUnitaire() * nombrePlaces;
        
        // Réduction pour clients fidèles
        if (client.estClientFidele()) {
            appliquerReduction(15); // 15% de réduction
        }
        
        return montant;
    }
    
    @Override
    public String getTypeReservation() {
        return "VOL ✈️";
    }
    
    public String getCompagnieAerienne() {
        return compagnieAerienne;
    }
    
    public String getClasseVol() {
        return classeVol;
    }
    
    @Override
    public String getDetailsReservation() {
        return String.format("%s → %s | %s | Classe %s | Places: %d | Vol %s",
            villeDepart, villeArrivee, compagnieAerienne, classeVol, 
            nombrePlaces, numeroVol);
    }
}