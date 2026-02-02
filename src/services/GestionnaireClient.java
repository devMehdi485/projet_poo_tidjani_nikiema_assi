package services;

import java.util.*;
import models.Client;

public class GestionnaireClient {
    private Map<Integer, Client> clients;
    private int prochainId;
    
    /**
     * Constructeur
     */
    public GestionnaireClient() {
        this.clients = new HashMap<>();
        this.prochainId = 1;
    }
    
    /**
     * Créer un nouveau client
     * 
     * @param nom Nom du client
     * @param prenom Prénom du client
     * @param email Email du client
     * @param telephone Téléphone du client
     * @return Le client créé
     */
    public Client creerClient(String nom, String prenom, String email, String telephone) {
        Client client = new Client(prochainId++, nom, prenom, email, telephone);
        clients.put(client.getId(), client);
        return client;
    }
    
    /**
     * Obtenir un client par ID
     * 
     * @param id L'identifiant du client
     * @return Le client ou null si non trouvé
     */
    public Client getClient(int id) {
        return clients.get(id);
    }
    
    /**
     * Rechercher un client par email
     * 
     * @param email L'email recherché
     * @return Le client ou null si non trouvé
     */
    public Client rechercherParEmail(String email) {
        return clients.values().stream()
            .filter(c -> c.getEmail().equalsIgnoreCase(email))
            .findFirst()
            .orElse(null);
    }
    
    /**
     * Rechercher un client par téléphone
     * 
     * @param telephone Le téléphone recherché
     * @return Le client ou null si non trouvé
     */
    public Client rechercherParTelephone(String telephone) {
        return clients.values().stream()
            .filter(c -> c.getTelephone().equals(telephone))
            .findFirst()
            .orElse(null);
    }
    
    /**
     * Obtenir tous les clients
     * 
     * @return La liste des clients
     */
    public List<Client> getTousLesClients() {
        return new ArrayList<>(clients.values());
    }
    
    /**
     * Obtenir tous les clients (alias pour compatibilité)
     * 
     * @return La liste des clients
     */
    public List<Client> getClients() {
        return getTousLesClients();
    }
    
    /**
     * Obtenir les clients fidèles
     * 
     * @return La liste des clients fidèles
     */
    public List<Client> getClientsFideles() {
        return clients.values().stream()
            .filter(Client::estClientFidele)
            .toList();
    }
    
    /**
     * Supprimer un client
     * 
     * @param id L'identifiant du client
     * @return true si supprimé
     */
    public boolean supprimerClient(int id) {
        return clients.remove(id) != null;
    }
    
    /**
     * Obtenir le nombre total de clients
     * 
     * @return Le nombre de clients
     */
    public int getNombreClients() {
        return clients.size();
    }
    
    /**
     * Obtenir le nombre de clients fidèles
     * 
     * @return Le nombre de clients fidèles
     */
    public int getNombreClientsFideles() {
        return (int) clients.values().stream()
            .filter(Client::estClientFidele)
            .count();
    }
    
    /**
     * Obtenir le top N des clients par montant dépensé
     * 
     * @param n Le nombre de clients à retourner
     * @return La liste des meilleurs clients
     */
    public List<Client> getTopClients(int n) {
        return clients.values().stream()
            .sorted((c1, c2) -> Double.compare(
                c2.getMontantTotalDepense(), 
                c1.getMontantTotalDepense()
            ))
            .limit(n)
            .toList();
    }
}
