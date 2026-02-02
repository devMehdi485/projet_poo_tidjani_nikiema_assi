package models;

import java.time.LocalDateTime;

/**
 * Réservation de bus - Polymorphisme
 */
public class ReservationBus extends ReservationTransport {
    private static final double TARIF_BASE_KM = 50.0; // FCFA par km
    private String compagnie;
    private String typeBus; // STANDARD, EXPRESS, VIP
    
    public ReservationBus(int id, Client client, LocalDateTime dateDebut,
                         LocalDateTime dateFin, String villeDepart, String villeArrivee,
                         int nombrePlaces, String numeroVol, String compagnie,
                         String typeBus) {
        super(id, client, dateDebut, dateFin, villeDepart, villeArrivee,
              nombrePlaces, numeroVol);
        this.compagnie = compagnie;
        this.typeBus = typeBus;
        this.montantTotal = calculerMontant();
    }
    
    @Override
    protected double getTarifUnitaire() {
        double tarif = calculerDistance() * TARIF_BASE_KM;
        
        // Majoration selon le type de bus
        switch (typeBus.toUpperCase()) {
            case "EXPRESS":
                tarif *= 1.3;
                break;
            case "VIP":
                tarif *= 1.8;
                break;
            default: // STANDARD
                tarif *= 1.0;
        }
        
        return tarif;
    }
    
    @Override
    public double calculerMontant() {
        double montant = getTarifUnitaire() * nombrePlaces;
        
        // Réduction pour clients fidèles
        if (client.estClientFidele()) {
            appliquerReduction(8); // 8% de réduction
        }
        
        return montant;
    }
    
    @Override
    public String getTypeReservation() {
        return "BUS 🚌";
    }
    
    @Override
    public String getDetailsReservation() {
        return String.format("%s → %s | %s | Type %s | Places: %d | Bus %s",
            villeDepart, villeArrivee, compagnie, typeBus,
            nombrePlaces, numeroVol);
    }
}