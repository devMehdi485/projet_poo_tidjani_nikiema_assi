package models;

public class HotelDisponible {
    private int id;
    private String nom;
    private String ville;
    private int nombreEtoiles;
    private double prixParNuit;
    private boolean petitDejeunerInclus;
    private int chambresDisponibles;

    public HotelDisponible(int id, String nom, String ville, int nombreEtoiles,
                          double prixParNuit, boolean petitDejeunerInclus,
                          int chambresDisponibles) {
        this.id = id;
        this.nom = nom;
        this.ville = ville;
        this.nombreEtoiles = nombreEtoiles;
        this.prixParNuit = prixParNuit;
        this.petitDejeunerInclus = petitDejeunerInclus;
        this.chambresDisponibles = chambresDisponibles;
    }

    // Getters
    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getVille() { return ville; }
    public int getNombreEtoiles() { return nombreEtoiles; }
    public double getPrixParNuit() { return prixParNuit; }
    public boolean isPetitDejeunerInclus() { return petitDejeunerInclus; }
    public int getChambresDisponibles() { return chambresDisponibles; }

    // Setters
    public void setChambresDisponibles(int chambres) { this.chambresDisponibles = chambres; }

    @Override
    public String toString() {
        String etoiles = "⭐".repeat(nombreEtoiles);
        String dejeuner = petitDejeunerInclus ? " (petit-déjeuner inclus)" : "";
        return String.format("%s %s - %s: €%.2f/nuit%s - %d chambres",
            etoiles, nom, ville, prixParNuit, dejeuner, chambresDisponibles);
    }
}
