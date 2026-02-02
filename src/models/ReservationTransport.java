package models;

import java.time.LocalDateTime;

public abstract class ReservationTransport extends Reservation {
    protected String villeDepart;
    protected String villeArrivee;
    protected int nombrePlaces;
    protected String numeroVol; // Peut être numéro de vol, train, bus
    
    /**
     * Constructeur pour les réservations de transport
     * 
     * @param id Identifiant unique
     * @param client Client effectuant la réservation
     * @param dateDebut Date/heure de départ
     * @param dateFin Date/heure d'arrivée
     * @param villeDepart Ville de départ
     * @param villeArrivee Ville d'arrivée
     * @param nombrePlaces Nombre de places réservées
     * @param numeroVol Numéro du vol/train/bus
     */
    protected ReservationTransport(int id, Client client, LocalDateTime dateDebut, 
                                   LocalDateTime dateFin, String villeDepart, 
                                   String villeArrivee, int nombrePlaces, String numeroVol) {
        super(id, client, dateDebut, dateFin);
        this.villeDepart = villeDepart;
        this.villeArrivee = villeArrivee;
        this.nombrePlaces = nombrePlaces;
        this.numeroVol = numeroVol;
    }
    
    /**
     * Méthode abstraite pour obtenir le tarif par personne
     * 
     * @return Le tarif unitaire
     */
    protected abstract double getTarifUnitaire();
    
    /**
     * Calculer la distance approximative (simulation)
     * 
     * @return La distance en km
     */
    protected double calculerDistance() {
        // Simulation simple - dans une vraie app, utiliser une API de calcul de distance
        int hash = (villeDepart + villeArrivee).hashCode();
        return Math.abs(hash % 1000) + 100; // Entre 100 et 1100 km
    }
    
    // Getters
    public String getVilleDepart() {
        return villeDepart;
    }
    
    public String getVilleArrivee() {
        return villeArrivee;
    }
    
    public int getNombrePlaces() {
        return nombrePlaces;
    }
    
    public String getNumeroVol() {
        return numeroVol;
    }
    
    @Override
    public String getDetailsReservation() {
        return String.format("%s → %s | Places: %d | N°: %s",
            villeDepart, villeArrivee, nombrePlaces, numeroVol);
    }
}
