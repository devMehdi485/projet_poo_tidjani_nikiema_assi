package models;

import java.util.ArrayList;
import java.util.List;

public class Client {
    private int id;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private List<Reservation> historique;
    
    /**
     * Constructeur complet
     * 
     * @param id Identifiant unique du client
     * @param nom Nom du client
     * @param prenom Prénom du client
     * @param email Email du client
     * @param telephone Téléphone du client
     */
    public Client(int id, String nom, String prenom, String email, String telephone) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.telephone = telephone;
        this.historique = new ArrayList<>();
    }
    
    /**
     * Ajouter une réservation à l'historique du client
     * 
     * @param reservation La réservation à ajouter
     */
    public void ajouterReservation(Reservation reservation) {
        this.historique.add(reservation);
    }
    
    /**
     * Obtenir le nombre total de réservations du client
     * 
     * @return Le nombre de réservations
     */
    public int getNombreReservations() {
        return historique.size();
    }
    
    /**
     * Obtenir le nombre de réservations payées
     * 
     * @return Le nombre de réservations payées
     */
    public int getNombreReservationsPayees() {
        return (int) historique.stream()
            .filter(r -> r.getStatut() == StatutReservation.PAYEE)
            .count();
    }
    
    /**
     * Vérifier si le client est fidèle (5+ réservations payées)
     * 
     * @return true si le client est fidèle
     */
    public boolean estClientFidele() {
        return getNombreReservationsPayees() >= 5;
    }
    
    /**
     * Calculer le montant total dépensé par le client
     * 
     * @return Le montant total
     */
    public double getMontantTotalDepense() {
        return historique.stream()
            .filter(r -> r.getStatut() == StatutReservation.PAYEE)
            .mapToDouble(Reservation::getMontantTotal)
            .sum();
    }
    
    // Getters et Setters
    public int getId() {
        return id;
    }
    
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public String getPrenom() {
        return prenom;
    }
    
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getTelephone() {
        return telephone;
    }
    
    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }
    
    public List<Reservation> getHistorique() {
        return new ArrayList<>(historique);
    }
    
    /**
     * Obtenir le nom complet du client
     * 
     * @return Le nom complet
     */
    public String getNomComplet() {
        return prenom + " " + nom;
    }
    
    @Override
    public String toString() {
        return String.format("Client #%d: %s %s - %s - Tel: %s [%d réservation(s)] %s",
            id, prenom, nom, email, telephone, 
            getNombreReservations(),
            estClientFidele() ? "⭐ CLIENT FIDÈLE" : "");
    }
}
