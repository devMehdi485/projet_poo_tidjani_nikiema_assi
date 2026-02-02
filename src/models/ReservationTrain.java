package models;

import java.time.LocalDateTime;

/**
 * Réservation de train - Polymorphisme
 */
public class ReservationTrain extends ReservationTransport {
    private static final double TARIF_BASE_KM = 75.0; // FCFA par km
    private String typeTrain; // TGV, INTERCITES, TER
    private boolean premierClasse;
    
    public ReservationTrain(int id, Client client, LocalDateTime dateDebut,
                           LocalDateTime dateFin, String villeDepart, String villeArrivee,
                           int nombrePlaces, String numeroVol, String typeTrain,
                           boolean premierClasse) {
        super(id, client, dateDebut, dateFin, villeDepart, villeArrivee,
              nombrePlaces, numeroVol);
        this.typeTrain = typeTrain;
        this.premierClasse = premierClasse;
        this.montantTotal = calculerMontant();
    }
    
    @Override
    protected double getTarifUnitaire() {
        double tarif = calculerDistance() * TARIF_BASE_KM;
        
        // Majoration selon le type de train
        switch (typeTrain.toUpperCase()) {
            case "TGV":
                tarif *= 1.5;
                break;
            case "INTERCITES":
                tarif *= 1.2;
                break;
            default: // TER
                tarif *= 1.0;
        }
        
        // Majoration première classe
        if (premierClasse) {
            tarif *= 1.5;
        }
        
        return tarif;
    }
    
    @Override
    public double calculerMontant() {
        double montant = getTarifUnitaire() * nombrePlaces;
        
        // Réduction pour clients fidèles
        if (client.estClientFidele()) {
            appliquerReduction(10); // 10% de réduction
        }
        
        return montant;
    }
    
    @Override
    public String getTypeReservation() {
        return "TRAIN 🚄";
    }
    
    @Override
    public String getDetailsReservation() {
        return String.format("%s → %s | %s | %s | Places: %d | Train %s",
            villeDepart, villeArrivee, typeTrain,
            premierClasse ? "1ère classe" : "2ème classe",
            nombrePlaces, numeroVol);
    }
}