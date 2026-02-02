package services;

import exceptions.*;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
import models.*;

public class GestionnaireReservation {
    private Map<Integer, Reservation> reservations;
    private int prochainId;
    
    /**
     * Constructeur
     */
    public GestionnaireReservation() {
        this.reservations = new HashMap<>();
        this.prochainId = 1;
    }
    
    /**
     * Créer une réservation de vol
     * 
     * @param client Le client
     * @param dateDebut Date de départ
     * @param dateFin Date d'arrivée
     * @param villeDepart Ville de départ
     * @param villeArrivee Ville d'arrivée
     * @param nombrePlaces Nombre de places
     * @param numeroVol Numéro du vol
     * @param compagnie Compagnie aérienne
     * @param classe Classe du vol
     * @return La réservation créée
     */
    public ReservationVol creerReservationVol(Client client, LocalDateTime dateDebut,
                                              LocalDateTime dateFin, String villeDepart,
                                              String villeArrivee, int nombrePlaces,
                                              String numeroVol, String compagnie,
                                              String classe) {
        ReservationVol reservation = new ReservationVol(
            prochainId++, client, dateDebut, dateFin, villeDepart, villeArrivee,
            nombrePlaces, numeroVol, compagnie, classe
        );
        
        reservations.put(reservation.getId(), reservation);
        client.ajouterReservation(reservation);
        
        return reservation;
    }
    
    /**
     * Créer une réservation de train
     */
    public ReservationTrain creerReservationTrain(Client client, LocalDateTime dateDebut,
                                                  LocalDateTime dateFin, String villeDepart,
                                                  String villeArrivee, int nombrePlaces,
                                                  String numeroTrain, String typeTrain,
                                                  boolean premierClasse) {
        ReservationTrain reservation = new ReservationTrain(
            prochainId++, client, dateDebut, dateFin, villeDepart, villeArrivee,
            nombrePlaces, numeroTrain, typeTrain, premierClasse
        );
        
        reservations.put(reservation.getId(), reservation);
        client.ajouterReservation(reservation);
        
        return reservation;
    }
    
    /**
     * Créer une réservation de bus
     */
    public ReservationBus creerReservationBus(Client client, LocalDateTime dateDebut,
                                              LocalDateTime dateFin, String villeDepart,
                                              String villeArrivee, int nombrePlaces,
                                              String numeroBus, String compagnie,
                                              String typeBus) {
        ReservationBus reservation = new ReservationBus(
            prochainId++, client, dateDebut, dateFin, villeDepart, villeArrivee,
            nombrePlaces, numeroBus, compagnie, typeBus
        );
        
        reservations.put(reservation.getId(), reservation);
        client.ajouterReservation(reservation);
        
        return reservation;
    }
    
    /**
     * Créer une réservation d'hôtel
     */
    public ReservationHotel creerReservationHotel(Client client, LocalDateTime dateDebut,
                                                  LocalDateTime dateFin, String nomHotel,
                                                  String ville, String typeChambre,
                                                  int nombreChambres, boolean petitDejeuner,
                                                  int nombreEtoiles) {
        ReservationHotel reservation = new ReservationHotel(
            prochainId++, client, dateDebut, dateFin, nomHotel, ville,
            typeChambre, nombreChambres, petitDejeuner, nombreEtoiles
        );
        
        reservations.put(reservation.getId(), reservation);
        client.ajouterReservation(reservation);
        
        return reservation;
    }
    
    /**
     * Créer une réservation d'événement
     */
    public ReservationEvenement creerReservationEvenement(Client client, LocalDateTime dateDebut,
                                                          LocalDateTime dateFin, String nomEvenement,
                                                          String lieu, String typeEvenement,
                                                          int nombreBillets, String categorie,
                                                          double prixUnitaire) {
        ReservationEvenement reservation = new ReservationEvenement(
            prochainId++, client, dateDebut, dateFin, nomEvenement, lieu,
            typeEvenement, nombreBillets, categorie, prixUnitaire
        );
        
        reservations.put(reservation.getId(), reservation);
        client.ajouterReservation(reservation);
        
        return reservation;
    }
    
    /**
     * Obtenir une réservation par ID
     * 
     * @param id L'identifiant de la réservation
     * @return La réservation ou null
     */
    public Reservation getReservation(int id) {
        return reservations.get(id);
    }
    
    /**
     * Annuler une réservation
     * 
     * @param id L'identifiant de la réservation
     * @throws AnnulationImpossibleException Si l'annulation est impossible
     */
    public void annulerReservation(int id) throws AnnulationImpossibleException {
        Reservation reservation = reservations.get(id);
        if (reservation == null) {
            throw new AnnulationImpossibleException("Réservation #" + id + " introuvable");
        }
        
        reservation.annuler();
    }
    
    /**
     * Payer une réservation
     * 
     * @param id L'identifiant de la réservation
     * @param montant Le montant payé
     * @throws PaiementRefuseException Si le paiement est refusé
     */
    public void payerReservation(int id, double montant) throws PaiementRefuseException {
        Reservation reservation = reservations.get(id);
        if (reservation == null) {
            throw new PaiementRefuseException("Réservation #" + id + " introuvable");
        }
        
        reservation.payer(montant);
    }
    
    /**
     * Confirmer une réservation
     * 
     * @param id L'identifiant de la réservation
     */
    public void confirmerReservation(int id) {
        Reservation reservation = reservations.get(id);
        if (reservation != null) {
            reservation.confirmer();
        }
    }
    
    /**
     * Obtenir toutes les réservations
     * 
     * @return La liste de toutes les réservations
     */
    public List<Reservation> getToutesLesReservations() {
        return new ArrayList<>(reservations.values());
    }
    
    /**
     * Obtenir les réservations par statut
     * 
     * @param statut Le statut recherché
     * @return La liste des réservations
     */
    public List<Reservation> getReservationsParStatut(StatutReservation statut) {
        return reservations.values().stream()
            .filter(r -> r.getStatut() == statut)
            .collect(Collectors.toList());
    }
    
    /**
     * Obtenir les réservations d'un client
     * 
     * @param client Le client
     * @return La liste des réservations du client
     */
    public List<Reservation> getReservationsClient(Client client) {
        return reservations.values().stream()
            .filter(r -> r.getClient().getId() == client.getId())
            .collect(Collectors.toList());
    }
    
    /**
     * Obtenir toutes les réservations
     * 
     * @return La liste de toutes les réservations
     */
    public List<Reservation> getReservations() {
        return new ArrayList<>(reservations.values());
    }
    
    /**
     * Obtenir les réservations par type
     * 
     * @param classe La classe du type de réservation
     * @return La liste des réservations
     */
    public <T extends Reservation> List<T> getReservationsParType(Class<T> classe) {
        return reservations.values().stream()
            .filter(classe::isInstance)
            .map(classe::cast)
            .collect(Collectors.toList());
    }
    
    /**
     * Calculer le chiffre d'affaire total
     * 
     * @return Le montant total
     */
    public double getChiffreAffaireTotal() {
        return reservations.values().stream()
            .filter(Reservation::estPayee)
            .mapToDouble(Reservation::getMontantTotal)
            .sum();
    }
    
    /**
     * Obtenir le nombre de réservations
     * 
     * @return Le nombre total de réservations
     */
    public int getNombreReservations() {
        return reservations.size();
    }
    
    /**
     * Obtenir le nombre de réservations payées
     * 
     * @return Le nombre de réservations payées
     */
    public int getNombreReservationsPayees() {
        return (int) reservations.values().stream()
            .filter(Reservation::estPayee)
            .count();
    }
    
    /**
     * Obtenir le prochain ID disponible
     * 
     * @return Le prochain ID
     */
    public int getProchainId() {
        return prochainId;
    }
    
    /**
     * Créer une réservation (méthode générique)
     * 
     * @param reservation La réservation à ajouter
     */
    public void creerReservation(Reservation reservation) {
        reservations.put(reservation.getId(), reservation);
        reservation.getClient().ajouterReservation(reservation);
        
        // Mettre à jour le prochainId si nécessaire
        if (reservation.getId() >= prochainId) {
            prochainId = reservation.getId() + 1;
        }
    }
    
    /**
     * Obtenir les statistiques par type de réservation
     * 
     * @return Map avec le type et le nombre
     */
    public Map<String, Long> getStatistiquesParType() {
        Map<String, Long> stats = new HashMap<>();
        
        stats.put("Vol", (long) getReservationsParType(ReservationVol.class).size());
        stats.put("Train", (long) getReservationsParType(ReservationTrain.class).size());
        stats.put("Bus", (long) getReservationsParType(ReservationBus.class).size());
        stats.put("Hôtel", (long) getReservationsParType(ReservationHotel.class).size());
        stats.put("Événement", (long) getReservationsParType(ReservationEvenement.class).size());
        
        return stats;
    }
}
