package services;

import java.util.*;
import models.Client;
import models.Utilisateur;
import models.Utilisateur.TypeUtilisateur;

public class GestionnaireUtilisateur {
    private static GestionnaireUtilisateur instance;
    private Map<String, Utilisateur> utilisateurs; // Key: nom (login)
    private int prochainId;
    private Utilisateur utilisateurCourant;
    
    /**
     * Constructeur privé pour singleton
     */
    private GestionnaireUtilisateur() {
        this.utilisateurs = new HashMap<>();
        this.prochainId = 1;
        this.utilisateurCourant = null;
        
        // Créer un admin par défaut
        creerAdmin("admin");
    }
    
    /**
     * Obtenir l'instance unique
     */
    public static GestionnaireUtilisateur getInstance() {
        if (instance == null) {
            instance = new GestionnaireUtilisateur();
        }
        return instance;
    }
    
    /**
     * Créer un nouvel admin
     */
    public Utilisateur creerAdmin(String nom) {
        Utilisateur admin = new Utilisateur(prochainId++, nom, TypeUtilisateur.ADMIN);
        utilisateurs.put(nom.toLowerCase(), admin);
        return admin;
    }
    
    /**
     * Créer un nouveau client
     */
    public Utilisateur creerClient(String nom, Client client) {
        Utilisateur utilisateur = new Utilisateur(prochainId++, nom, TypeUtilisateur.CLIENT, client);
        utilisateurs.put(nom.toLowerCase(), utilisateur);
        return utilisateur;
    }
    
    /**
     * Se connecter
     */
    public boolean seConnecter(String nom) {
        Utilisateur user = utilisateurs.get(nom.toLowerCase());
        if (user != null) {
            utilisateurCourant = user;
            return true;
        }
        return false;
    }
    
    /**
     * Se déconnecter
     */
    public void seDeconnecter() {
        utilisateurCourant = null;
    }
    
    /**
     * Obtenir l'utilisateur courant
     */
    public Utilisateur getUtilisateurCourant() {
        return utilisateurCourant;
    }
    
    /**
     * Vérifier si un utilisateur est connecté
     */
    public boolean estConnecte() {
        return utilisateurCourant != null;
    }
    
    /**
     * Vérifier si l'utilisateur courant est un admin
     */
    public boolean estAdmin() {
        return estConnecte() && utilisateurCourant.estAdmin();
    }
    
    /**
     * Vérifier si l'utilisateur courant est un client
     */
    public boolean estClient() {
        return estConnecte() && utilisateurCourant.estClient();
    }
    
    /**
     * Vérifier si un nom d'utilisateur existe
     */
    public boolean nomExiste(String nom) {
        return utilisateurs.containsKey(nom.toLowerCase());
    }
    
    /**
     * Obtenir tous les utilisateurs
     */
    public List<Utilisateur> getTousLesUtilisateurs() {
        return new ArrayList<>(utilisateurs.values());
    }
    
    /**
     * Obtenir tous les clients
     */
    public List<Utilisateur> getClients() {
        return utilisateurs.values().stream()
            .filter(Utilisateur::estClient)
            .toList();
    }
    
    /**
     * Obtenir tous les admins
     */
    public List<Utilisateur> getAdmins() {
        return utilisateurs.values().stream()
            .filter(Utilisateur::estAdmin)
            .toList();
    }
}
