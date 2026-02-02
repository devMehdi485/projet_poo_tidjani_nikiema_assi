
package models;

import interfaces.*;
import exceptions.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public abstract class Reservation implements Annulable, Modifiable, Payable {
    // Attributs protégés accessibles aux sous-classes
    protected int id;
    protected Client client;
    protected LocalDateTime dateReservation;
    protected LocalDateTime dateDebut;
    protected LocalDateTime dateFin;
    protected double montantTotal;
    protected StatutReservation statut;
    protected boolean estPayee;
    
    /**
     * Constructeur protégé pour les sous-classes
     * 
     * @param id Identifiant unique
     * @param client Client effectuant la réservation
     * @param dateDebut Date de début de la réservation
     * @param dateFin Date de fin de la réservation
     */
    protected Reservation(int id, Client client, LocalDateTime dateDebut, LocalDateTime dateFin) {
        this.id = id;
        this.client = client;
        this.dateReservation = LocalDateTime.now();
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.statut = StatutReservation.EN_ATTENTE;
        this.estPayee = false;
    }
    
    /**
     * Méthode abstraite pour calculer le montant
     * Chaque type de réservation calcule son montant différemment (polymorphisme)
     * 
     * @return Le montant calculé
     */
    public abstract double calculerMontant();
    
    /**
     * Méthode abstraite pour obtenir le type de réservation
     * 
     * @return Le type de réservation
     */
    public abstract String getTypeReservation();
    
    /**
     * Méthode abstraite pour obtenir les détails spécifiques
     * 
     * @return Les détails de la réservation
     */
    public abstract String getDetailsReservation();
    
    // Implémentation de l'interface Annulable
    @Override
    public boolean annuler() throws AnnulationImpossibleException {
        if (!peutEtreAnnulee()) {
            throw new AnnulationImpossibleException(
                "Impossible d'annuler cette réservation (statut: " + statut + ")"
            );
        }
        
        // Vérifier le délai d'annulation (24h avant le début)
        LocalDateTime limiteAnnulation = dateDebut.minusHours(24);
        if (LocalDateTime.now().isAfter(limiteAnnulation)) {
            throw new AnnulationImpossibleException(
                "Annulation impossible moins de 24h avant le début"
            );
        }
        
        this.statut = StatutReservation.ANNULEE;
        return true;
    }
    
    @Override
    public boolean peutEtreAnnulee() {
        return (statut == StatutReservation.EN_ATTENTE || 
                statut == StatutReservation.CONFIRMEE) &&
               LocalDateTime.now().isBefore(dateDebut.minusHours(24));
    }
    
    // Implémentation de l'interface Modifiable
    @Override
    public boolean modifier(LocalDateTime nouvelleDate) throws AnnulationImpossibleException {
        if (!peutEtreModifiee()) {
            throw new AnnulationImpossibleException(
                "Impossible de modifier cette réservation (statut: " + statut + ")"
            );
        }
        
        this.dateDebut = nouvelleDate;
        return true;
    }
    
    @Override
    public boolean peutEtreModifiee() {
        return (statut == StatutReservation.EN_ATTENTE || 
                statut == StatutReservation.CONFIRMEE) &&
               !estPayee &&
               LocalDateTime.now().isBefore(dateDebut.minusHours(48));
    }
    
    // Implémentation de l'interface Payable
    @Override
    public boolean payer(double montant) throws PaiementRefuseException {
        if (estPayee) {
            throw new PaiementRefuseException("Cette réservation est déjà payée");
        }
        
        if (statut == StatutReservation.ANNULEE) {
            throw new PaiementRefuseException("Impossible de payer une réservation annulée");
        }
        
        if (montant < montantTotal) {
            throw new PaiementRefuseException(
                String.format("Montant insuffisant. Requis: %.2f FCFA, Reçu: %.2f FCFA",
                            montantTotal, montant)
            );
        }
        
        this.estPayee = true;
        this.statut = StatutReservation.PAYEE;
        return true;
    }
    
    @Override
    public double getMontantTotal() {
        return montantTotal;
    }
    
    @Override
    public boolean estPayee() {
        return estPayee;
    }
    
    /**
     * Confirmer la réservation
     */
    public void confirmer() {
        if (statut == StatutReservation.EN_ATTENTE) {
            this.statut = StatutReservation.CONFIRMEE;
        }
    }
    
    /**
     * Appliquer une réduction (pour clients fidèles par exemple)
     * 
     * @param pourcentage Le pourcentage de réduction (0-100)
     */
    protected void appliquerReduction(double pourcentage) {
        if (pourcentage > 0 && pourcentage <= 100) {
            this.montantTotal *= (1 - pourcentage / 100);
        }
    }
    
    // Getters
    public int getId() {
        return id;
    }
    
    public Client getClient() {
        return client;
    }
    
    public LocalDateTime getDateReservation() {
        return dateReservation;
    }
    
    public LocalDateTime getDateDebut() {
        return dateDebut;
    }
    
    public LocalDateTime getDateFin() {
        return dateFin;
    }
    
    public StatutReservation getStatut() {
        return statut;
    }
    
    public void setStatut(StatutReservation statut) {
        this.statut = statut;
    }
    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return String.format(
            "╔════════════════════════════════════════════════════════════════╗\n" +
            "║ RÉSERVATION #%d - %s\n" +
            "╠════════════════════════════════════════════════════════════════╣\n" +
            "║ Client      : %s\n" +
            "║ Type        : %s\n" +
            "║ Période     : %s → %s\n" +
            "║ Montant     : %.2f FCFA\n" +
            "║ Statut      : %s %s\n" +
            "║ Détails     : %s\n" +
            "╚════════════════════════════════════════════════════════════════╝",
            id, getTypeReservation(),
            client.getNomComplet(),
            getTypeReservation(),
            dateDebut.format(formatter),
            dateFin.format(formatter),
            montantTotal,
            statut,
            estPayee ? "✓ PAYÉE" : "⚠ NON PAYÉE",
            getDetailsReservation()
        );
    }
}
