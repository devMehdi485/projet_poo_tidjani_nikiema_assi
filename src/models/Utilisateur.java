package models;

public class Utilisateur {
    private int id;
    private String nom;
    private String motDePasse;
    private TypeUtilisateur type;
    private Client clientAssocie; // Null pour les admins
    
    public enum TypeUtilisateur {
        CLIENT,
        ADMIN
    }
    
    /**
     * Constructeur pour un client
     */
    public Utilisateur(int id, String nom, TypeUtilisateur type, Client clientAssocie) {
        this.id = id;
        this.nom = nom;
        this.type = type;
        this.clientAssocie = clientAssocie;
    }
    
    /**
     * Constructeur pour un admin
     */
    public Utilisateur(int id, String nom, TypeUtilisateur type) {
        this(id, nom, type, null);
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
    
    public TypeUtilisateur getType() {
        return type;
    }
    
    public boolean estClient() {
        return type == TypeUtilisateur.CLIENT;
    }
    
    public boolean estAdmin() {
        return type == TypeUtilisateur.ADMIN;
    }
    
    public Client getClientAssocie() {
        return clientAssocie;
    }
    
    public void setClientAssocie(Client client) {
        this.clientAssocie = client;
    }
    
    @Override
    public String toString() {
        return nom + " (" + type + ")";
    }
}
