package models;

import java.time.LocalDateTime;

public class VolDisponible {
    private int id;
    private String villeDepart;
    private String villeArrivee;
    private LocalDateTime dateDepart;
    private LocalDateTime dateArrivee;
    private String compagnie;
    private String numeroVol;
    private double prixEconomique;
    private double prixBusiness;
    private int placesDisponibles;

    public VolDisponible(int id, String villeDepart, String villeArrivee, 
                         LocalDateTime dateDepart, LocalDateTime dateArrivee,
                         String compagnie, String numeroVol, 
                         double prixEconomique, double prixBusiness,
                         int placesDisponibles) {
        this.id = id;
        this.villeDepart = villeDepart;
        this.villeArrivee = villeArrivee;
        this.dateDepart = dateDepart;
        this.dateArrivee = dateArrivee;
        this.compagnie = compagnie;
        this.numeroVol = numeroVol;
        this.prixEconomique = prixEconomique;
        this.prixBusiness = prixBusiness;
        this.placesDisponibles = placesDisponibles;
    }

    // Getters
    public int getId() { return id; }
    public String getVilleDepart() { return villeDepart; }
    public String getVilleArrivee() { return villeArrivee; }
    public LocalDateTime getDateDepart() { return dateDepart; }
    public LocalDateTime getDateArrivee() { return dateArrivee; }
    public String getCompagnie() { return compagnie; }
    public String getNumeroVol() { return numeroVol; }
    public double getPrixEconomique() { return prixEconomique; }
    public double getPrixBusiness() { return prixBusiness; }
    public int getPlacesDisponibles() { return placesDisponibles; }

    // Setters
    public void setPlacesDisponibles(int places) { this.placesDisponibles = places; }

    @Override
    public String toString() {
        return String.format("Vol %s: %s → %s le %s (€%.2f éco / €%.2f business) - %d places",
            numeroVol, villeDepart, villeArrivee, 
            dateDepart.toLocalDate(), prixEconomique, prixBusiness, placesDisponibles);
    }
}
