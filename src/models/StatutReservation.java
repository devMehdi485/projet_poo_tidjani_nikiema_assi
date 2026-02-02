package models;

public enum StatutReservation {
    EN_ATTENTE("En attente"),
    
    /**
     * Réservation confirmée
     */
    CONFIRMEE("Confirmée"),
    
    /**
     * Réservation annulée
     */
    ANNULEE("Annulée"),
    
    /**
     * Réservation payée
     */
    PAYEE("Payée"),
    
    /**
     * Réservation expirée
     */
    EXPIREE("Expirée");
    
    private final String libelle;
    
    /**
     * Constructeur de l'énumération
     * @param libelle Le libellé du statut
     */
    StatutReservation(String libelle) {
        this.libelle = libelle;
    }
    
    /**
     * Obtenir le libellé du statut
     * @return Le libellé
     */
    public String getLibelle() {
        return libelle;
    }
    
    @Override
    public String toString() {
        return libelle;
    }
}
