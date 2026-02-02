package models;

import java.time.LocalDateTime;

public class ReservationEvenement extends Reservation {
    private String nomEvenement;
    private String lieu;
    private String typeEvenement; // CONCERT, CONFERENCE, SPECTACLE, SPORT
    private int nombreBillets;
    private String categorieBillet; // VIP, NORMAL, ECONOMIQUE
    private double prixUnitaire;
    
    /**
     * Constructeur
     */
    public ReservationEvenement(int id, Client client, LocalDateTime dateDebut,
                               LocalDateTime dateFin, String nomEvenement, String lieu,
                               String typeEvenement, int nombreBillets,
                               String categorieBillet, double prixUnitaire) {
        super(id, client, dateDebut, dateFin);
        this.nomEvenement = nomEvenement;
        this.lieu = lieu;
        this.typeEvenement = typeEvenement;
        this.nombreBillets = nombreBillets;
        this.categorieBillet = categorieBillet;
        this.prixUnitaire = prixUnitaire;
        this.montantTotal = calculerMontant();
    }
    
    /**
     * Obtenir le tarif par billet avec majoration selon la catégorie
     * 
     * @return Le tarif unitaire
     */
    private double getTarifParBillet() {
        double tarif = prixUnitaire;
        
        // Majoration selon la catégorie
        switch (categorieBillet.toUpperCase()) {
            case "VIP":
                tarif *= 2.5;
                break;
            case "NORMAL":
                tarif *= 1.0;
                break;
            case "ECONOMIQUE":
                tarif *= 0.7;
                break;
        }
        
        return tarif;
    }
    
    @Override
    public double calculerMontant() {
        double montant = getTarifParBillet() * nombreBillets;
        
        // Réduction pour groupe (5+ billets)
        if (nombreBillets >= 5) {
            montant = montant * 0.85; // 15% de réduction groupe
        }
        
        // Réduction pour clients fidèles
        if (client.estClientFidele()) {
            montant = montant * 0.9; // 10% de réduction
        }
        
        return montant;
    }
    
    @Override
    public String getTypeReservation() {
        String emoji;
        switch (typeEvenement.toUpperCase()) {
            case "CONCERT":
                emoji = "🎵";
                break;
            case "CONFERENCE":
                emoji = "🎤";
                break;
            case "SPECTACLE":
                emoji = "🎭";
                break;
            case "SPORT":
                emoji = "⚽";
                break;
            default:
                emoji = "🎫";
        }
        return typeEvenement.toUpperCase() + " " + emoji;
    }
    
    @Override
    public String getDetailsReservation() {
        return String.format("%s @ %s | %d billet(s) %s | Prix unitaire: %.0f FCFA",
            nomEvenement, lieu, nombreBillets, categorieBillet, getTarifParBillet());
    }
    
    // Getters
    public String getNomEvenement() {
        return nomEvenement;
    }
    
    public String getLieu() {
        return lieu;
    }
    
    public String getTypeEvenement() {
        return typeEvenement;
    }
    
    public int getNombreBillets() {
        return nombreBillets;
    }
    
    public String getCategorieBillet() {
        return categorieBillet;
    }
    
    public double getPrixUnitaire() {
        return prixUnitaire;
    }
}
