package models;

import java.time.LocalDateTime;

public class EvenementDisponible {
    private int id;
    private String nom;
    private String lieu;
    private LocalDateTime dateEvenement;
    private String type; // Concert, Conférence, Sport, etc.
    private double prixBillet;
    private int billetsDisponibles;

    public EvenementDisponible(int id, String nom, String lieu, 
                              LocalDateTime dateEvenement, String type,
                              double prixBillet, int billetsDisponibles) {
        this.id = id;
        this.nom = nom;
        this.lieu = lieu;
        this.dateEvenement = dateEvenement;
        this.type = type;
        this.prixBillet = prixBillet;
        this.billetsDisponibles = billetsDisponibles;
    }

    // Getters
    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getLieu() { return lieu; }
    public LocalDateTime getDateEvenement() { return dateEvenement; }
    public String getType() { return type; }
    public double getPrixBillet() { return prixBillet; }
    public int getBilletsDisponibles() { return billetsDisponibles; }

    // Setters
    public void setBilletsDisponibles(int billets) { this.billetsDisponibles = billets; }

    @Override
    public String toString() {
        return String.format("%s [%s] - %s le %s: €%.2f - %d billets",
            nom, type, lieu, dateEvenement.toLocalDate(), prixBillet, billetsDisponibles);
    }
}
