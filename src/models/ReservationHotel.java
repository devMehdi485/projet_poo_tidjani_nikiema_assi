package models;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class ReservationHotel extends Reservation {
    private static final double TARIF_BASE_NUIT = 15000.0; // FCFA par nuit
    
    private String nomHotel;
    private String ville;
    private String typeChambre; // SIMPLE, DOUBLE, SUITE
    private int nombreChambres;
    private boolean petitDejeunerInclus;
    private int nombreEtoiles; // 1 à 5
    
    /**
     * Constructeur
     */
    public ReservationHotel(int id, Client client, LocalDateTime dateDebut,
                           LocalDateTime dateFin, String nomHotel, String ville,
                           String typeChambre, int nombreChambres,
                           boolean petitDejeunerInclus, int nombreEtoiles) {
        super(id, client, dateDebut, dateFin);
        this.nomHotel = nomHotel;
        this.ville = ville;
        this.typeChambre = typeChambre;
        this.nombreChambres = nombreChambres;
        this.petitDejeunerInclus = petitDejeunerInclus;
        this.nombreEtoiles = Math.min(5, Math.max(1, nombreEtoiles));
        this.montantTotal = calculerMontant();
    }
    
    /**
     * Calculer le nombre de nuits
     * 
     * @return Le nombre de nuits
     */
    private long calculerNombreNuits() {
        return ChronoUnit.DAYS.between(dateDebut, dateFin);
    }
    
    /**
     * Obtenir le tarif par nuit et par chambre
     * 
     * @return Le tarif unitaire
     */
    private double getTarifParNuit() {
        double tarif = TARIF_BASE_NUIT;
        
        // Ajustement selon le nombre d'étoiles
        tarif *= (1 + (nombreEtoiles - 3) * 0.3); // ±30% par étoile depuis 3 étoiles
        
        // Majoration selon le type de chambre
        switch (typeChambre.toUpperCase()) {
            case "DOUBLE":
                tarif *= 1.4;
                break;
            case "SUITE":
                tarif *= 2.5;
                break;
            default: // SIMPLE
                tarif *= 1.0;
        }
        
        // Supplément petit-déjeuner
        if (petitDejeunerInclus) {
            tarif += 2500; // 2500 FCFA par nuit
        }
        
        return tarif;
    }
    
    @Override
    public double calculerMontant() {
        long nombreNuits = calculerNombreNuits();
        if (nombreNuits <= 0) {
            nombreNuits = 1;
        }
        
        double montant = getTarifParNuit() * nombreNuits * nombreChambres;
        
        // Réduction pour séjour longue durée (7+ nuits)
        if (nombreNuits >= 7) {
            montant = montant * 0.9; // 10% de réduction
        }
        
        // Réduction pour clients fidèles
        if (client.estClientFidele()) {
            montant = montant * 0.88; // 12% de réduction
        }
        
        return montant;
    }
    
    @Override
    public String getTypeReservation() {
        return "HÔTEL 🏨";
    }
    
    @Override
    public String getDetailsReservation() {
        return String.format("%s à %s | %s (%d⭐) | %d chambre(s) %s | %d nuit(s) %s",
            nomHotel, ville, typeChambre, nombreEtoiles, nombreChambres,
            typeChambre, calculerNombreNuits(),
            petitDejeunerInclus ? "avec petit-déjeuner" : "");
    }
    
    // Getters
    public String getNomHotel() {
        return nomHotel;
    }
    
    public String getVille() {
        return ville;
    }
    
    public String getTypeChambre() {
        return typeChambre;
    }
    
    public int getNombreChambres() {
        return nombreChambres;
    }
    
    public boolean isPetitDejeunerInclus() {
        return petitDejeunerInclus;
    }
    
    public int getNombreEtoiles() {
        return nombreEtoiles;
    }
}
