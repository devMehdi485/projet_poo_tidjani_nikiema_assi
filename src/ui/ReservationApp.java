package ui;

import javafx.application.Application;
import javafx.stage.Stage;
import services.*;
import models.*;
import java.time.LocalDateTime;

public class ReservationApp extends Application {
    
    private GestionnaireClient gestionnaireClient;
    private GestionnaireReservation gestionnaireReservation;
    private GestionnaireUtilisateur gestionnaireUtilisateur;
    
    @Override
    public void start(Stage stage) {
        // Initialiser les services
        gestionnaireClient = new GestionnaireClient();
        gestionnaireReservation = new GestionnaireReservation();
        gestionnaireUtilisateur = GestionnaireUtilisateur.getInstance();
        
        // Initialiser des données de test
        initialiserDonnees();
        
        // Afficher l'écran de connexion
        new LoginInterface(stage, gestionnaireClient, gestionnaireReservation, gestionnaireUtilisateur).afficher();
    }
    
    /**
     * Initialiser des données de démonstration
     */
    private void initialiserDonnees() {
        // Créer quelques clients de test
        Client client1 = gestionnaireClient.creerClient("Kouassi", "Jean", "kouassi.jean@email.com", "+225 07 12 34 56 78");
        Client client2 = gestionnaireClient.creerClient("Yao", "Marie", "yao.marie@email.com", "+225 05 98 76 54 32");
        Client client3 = gestionnaireClient.creerClient("Koffi", "Pierre", "koffi.pierre@email.com", "+225 01 23 45 67 89");
        
        // Créer des utilisateurs clients
        gestionnaireUtilisateur.creerClient("jean", client1);
        gestionnaireUtilisateur.creerClient("marie", client2);
        gestionnaireUtilisateur.creerClient("pierre", client3);
        
        // Admin par défaut déjà créé dans GestionnaireUtilisateur
        
        // Créer quelques réservations de test
        LocalDateTime maintenant = LocalDateTime.now();
        
        // Vol pour client1
        ReservationVol vol1 = new ReservationVol(
            gestionnaireReservation.getProchainId(), client1,
            maintenant.plusDays(7), maintenant.plusDays(7).plusHours(6),
            "Abidjan", "Paris", 1, "AF456", "Air France", "ECONOMIQUE"
        );
        gestionnaireReservation.creerReservation(vol1);
        
        // Hôtel pour client1
        ReservationHotel hotel1 = new ReservationHotel(
            gestionnaireReservation.getProchainId(), client1,
            maintenant.plusDays(7), maintenant.plusDays(14),
            "Hôtel Ivoire", "Abidjan", "SUITE", 1, true, 5
        );
        gestionnaireReservation.creerReservation(hotel1);
        
        // Événement pour client2
        ReservationEvenement event1 = new ReservationEvenement(
            gestionnaireReservation.getProchainId(), client2,
            maintenant.plusDays(3), maintenant.plusDays(3).plusHours(3),
            "Concert Magic System", "Palais de la Culture", "CONCERT",
            2, "VIP", 15000.0
        );
        gestionnaireReservation.creerReservation(event1);
        
        // Train pour client3
        ReservationTrain train1 = new ReservationTrain(
            gestionnaireReservation.getProchainId(), client3,
            maintenant.plusDays(2), maintenant.plusDays(2).plusHours(4),
            "Abidjan", "Ouagadougou", 1, "T123", "SITARAIL", true
        );
        gestionnaireReservation.creerReservation(train1);
        
        // Bus pour client3
        ReservationBus bus1 = new ReservationBus(
            gestionnaireReservation.getProchainId(), client3,
            maintenant.plusDays(1), maintenant.plusDays(1).plusHours(5),
            "Abidjan", "Yamoussoukro", 1, "B789", "UTB", "VIP"
        );
        gestionnaireReservation.creerReservation(bus1);
    }
    
    /**
     * Point d'entrée de l'application
     */
    public static void main(String[] args) {
        launch(args);
    }
}
