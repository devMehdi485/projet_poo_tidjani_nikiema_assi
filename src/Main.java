import models.*;
import services.*;
import exceptions.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*; 

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static GestionnaireClient gestionnaireClient = new GestionnaireClient();
    private static GestionnaireReservation gestionnaireReservation = new GestionnaireReservation();
    
    public static void main(String[] args) {
        // Initialiser des données de démonstration
        initialiserDonnees();
        
        System.out.println("\n╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                              ║");
        System.out.println("║     SYSTÈME DE RÉSERVATION MULTI-SERVICES                    ║");
        System.out.println("║     Transport • Hôtel • Événements                           ║");
        System.out.println("║                                                              ║");
        System.out.println("║     Projet POO - S5 IIAA - Institut 2iE                     ║");
        System.out.println("║                                                              ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝\n");
        
        boolean continuer = true;
        while (continuer) {
            afficherMenuPrincipal();
            
            try {
                int choix = lireEntier("Votre choix: ");
                
                switch (choix) {
                    case 1:
                        menuReservationTransport();
                        break;
                    case 2:
                        menuReservationHotel();
                        break;
                    case 3:
                        menuReservationEvenement();
                        break;
                    case 4:
                        afficherToutesReservations();
                        break;
                    case 5:
                        gererReservation();
                        break;
                    case 6:
                        afficherClients();
                        break;
                    case 7:
                        afficherStatistiques();
                        break;
                    case 0:
                        System.out.println("\n╔══════════════════════════════════════════════════════════════╗");
                        System.out.println("║  Merci d'avoir utilisé notre système de réservation !       ║");
                        System.out.println("║  Au revoir ! 👋                                              ║");
                        System.out.println("╚══════════════════════════════════════════════════════════════╝\n");
                        continuer = false;
                        break;
                    default:
                        System.out.println("\n❌ Choix invalide. Veuillez réessayer.\n");
                }
            } catch (InputMismatchException e) {
                System.out.println("\n❌ Erreur: Veuillez entrer un nombre valide.\n");
                scanner.nextLine(); // Vider le buffer
            } catch (Exception e) {
                System.out.println("\n❌ Erreur: " + e.getMessage() + "\n");
                e.printStackTrace();
            }
        }
        
        scanner.close();
    }
    
    /**
     * Afficher le menu principal
     */
    private static void afficherMenuPrincipal() {
        System.out.println("┌──────────────────────── MENU PRINCIPAL ───────────────────────────┐");
        System.out.println("│                                                                   │");
        System.out.println("│  RÉSERVER                                                         │");
        System.out.println("│    1. ✈️  Transport (Vol, Train, Bus)                             │");
        System.out.println("│    2. 🏨 Hôtel                                                     │");
        System.out.println("│    3. 🎫 Événement (Concert, Spectacle, Sport...)                 │");
        System.out.println("│                                                                   │");
        System.out.println("│  CONSULTER                                                        │");
        System.out.println("│    4. 📋 Toutes mes réservations                                  │");
        System.out.println("│    5. 🔧 Gérer une réservation (Payer, Annuler, Modifier)        │");
        System.out.println("│    6. 👥 Liste des clients                                        │");
        System.out.println("│    7. 📊 Statistiques                                             │");
        System.out.println("│                                                                   │");
        System.out.println("│    0. 🚪 Quitter                                                  │");
        System.out.println("│                                                                   │");
        System.out.println("└───────────────────────────────────────────────────────────────────┘");
    }
    
    /**
     * Menu réservation transport
     */
    private static void menuReservationTransport() {
        System.out.println("\n═══ RÉSERVATION TRANSPORT ═══\n");
        System.out.println("Type de transport:");
        System.out.println("  1. ✈️  Vol");
        System.out.println("  2. 🚄 Train");
        System.out.println("  3. 🚌 Bus");
        
        int type = lireEntier("\nVotre choix: ");
        
        Client client = selectionnerClient();
        if (client == null) return;
        
        System.out.println("\nVille de départ: ");
        String depart = scanner.nextLine();
        
        System.out.println("Ville d'arrivée: ");
        String arrivee = scanner.nextLine();
        
        int nombrePlaces = lireEntier("Nombre de places: ");
        
        LocalDateTime dateDebut = LocalDateTime.now().plusDays(7);
        LocalDateTime dateFin = dateDebut.plusHours(2);
        
        try {
            Reservation reservation = null;
            
            switch (type) {
                case 1: // Vol
                    System.out.println("Compagnie aérienne: ");
                    String compagnie = scanner.nextLine();
                    System.out.println("Classe (ECONOMIQUE/AFFAIRES/PREMIERE): ");
                    String classe = scanner.nextLine();
                    String numeroVol = "FL" + (int)(Math.random() * 9000 + 1000);
                    
                    reservation = gestionnaireReservation.creerReservationVol(
                        client, dateDebut, dateFin, depart, arrivee, nombrePlaces,
                        numeroVol, compagnie, classe
                    );
                    break;
                    
                case 2: // Train
                    System.out.println("Type de train (TGV/INTERCITES/TER): ");
                    String typeTrain = scanner.nextLine();
                    System.out.println("Première classe? (oui/non): ");
                    boolean premiereClasse = scanner.nextLine().equalsIgnoreCase("oui");
                    String numeroTrain = "TR" + (int)(Math.random() * 9000 + 1000);
                    
                    reservation = gestionnaireReservation.creerReservationTrain(
                        client, dateDebut, dateFin, depart, arrivee, nombrePlaces,
                        numeroTrain, typeTrain, premiereClasse
                    );
                    break;
                    
                case 3: // Bus
                    System.out.println("Compagnie de bus: ");
                    String compagnieBus = scanner.nextLine();
                    System.out.println("Type (STANDARD/EXPRESS/VIP): ");
                    String typeBus = scanner.nextLine();
                    String numeroBus = "BUS" + (int)(Math.random() * 900 + 100);
                    
                    reservation = gestionnaireReservation.creerReservationBus(
                        client, dateDebut, dateFin, depart, arrivee, nombrePlaces,
                        numeroBus, compagnieBus, typeBus
                    );
                    break;
            }
            
            if (reservation != null) {
                System.out.println("\n✅ Réservation créée avec succès!\n");
                System.out.println(reservation);
            }
            
        } catch (Exception e) {
            System.out.println("\n❌ Erreur lors de la création: " + e.getMessage());
        }
    }
    
    /**
     * Menu réservation hôtel
     */
    private static void menuReservationHotel() {
        System.out.println("\n═══ RÉSERVATION HÔTEL ═══\n");
        
        Client client = selectionnerClient();
        if (client == null) return;
        
        System.out.println("Nom de l'hôtel: ");
        String nomHotel = scanner.nextLine();
        
        System.out.println("Ville: ");
        String ville = scanner.nextLine();
        
        System.out.println("Type de chambre (SIMPLE/DOUBLE/SUITE): ");
        String typeChambre = scanner.nextLine();
        
        int nombreChambres = lireEntier("Nombre de chambres: ");
        int nombreNuits = lireEntier("Nombre de nuits: ");
        
        System.out.println("Petit-déjeuner inclus? (oui/non): ");
        boolean petitDejeuner = scanner.nextLine().equalsIgnoreCase("oui");
        
        int etoiles = lireEntier("Nombre d'étoiles (1-5): ");
        
        LocalDateTime dateDebut = LocalDateTime.now().plusDays(7);
        LocalDateTime dateFin = dateDebut.plusDays(nombreNuits);
        
        try {
            ReservationHotel reservation = gestionnaireReservation.creerReservationHotel(
                client, dateDebut, dateFin, nomHotel, ville, typeChambre,
                nombreChambres, petitDejeuner, etoiles
            );
            
            System.out.println("\n✅ Réservation créée avec succès!\n");
            System.out.println(reservation);
            
        } catch (Exception e) {
            System.out.println("\n❌ Erreur: " + e.getMessage());
        }
    }
    
    /**
     * Menu réservation événement
     */
    private static void menuReservationEvenement() {
        System.out.println("\n═══ RÉSERVATION ÉVÉNEMENT ═══\n");
        
        Client client = selectionnerClient();
        if (client == null) return;
        
        System.out.println("Nom de l'événement: ");
        String nomEvent = scanner.nextLine();
        
        System.out.println("Lieu: ");
        String lieu = scanner.nextLine();
        
        System.out.println("Type (CONCERT/CONFERENCE/SPECTACLE/SPORT): ");
        String typeEvent = scanner.nextLine();
        
        int nombreBillets = lireEntier("Nombre de billets: ");
        
        System.out.println("Catégorie (VIP/NORMAL/ECONOMIQUE): ");
        String categorie = scanner.nextLine();
        
        double prixBase = lireDouble("Prix unitaire de base: ");
        
        LocalDateTime dateDebut = LocalDateTime.now().plusDays(14);
        LocalDateTime dateFin = dateDebut.plusHours(3);
        
        try {
            ReservationEvenement reservation = gestionnaireReservation.creerReservationEvenement(
                client, dateDebut, dateFin, nomEvent, lieu, typeEvent,
                nombreBillets, categorie, prixBase
            );
            
            System.out.println("\n✅ Réservation créée avec succès!\n");
            System.out.println(reservation);
            
        } catch (Exception e) {
            System.out.println("\n❌ Erreur: " + e.getMessage());
        }
    }
    
    /**
     * Afficher toutes les réservations
     */
    private static void afficherToutesReservations() {
        System.out.println("\n═══ TOUTES LES RÉSERVATIONS ═══\n");
        
        List<Reservation> reservations = gestionnaireReservation.getToutesLesReservations();
        
        if (reservations.isEmpty()) {
            System.out.println("Aucune réservation trouvée.\n");
            return;
        }
        
        for (Reservation r : reservations) {
            System.out.println(r);
            System.out.println();
        }
    }
    
    /**
     * Gérer une réservation (payer, annuler, modifier)
     */
    private static void gererReservation() {
        System.out.println("\n═══ GESTION RÉSERVATION ═══\n");
        
        int id = lireEntier("ID de la réservation: ");
        Reservation reservation = gestionnaireReservation.getReservation(id);
        
        if (reservation == null) {
            System.out.println("\n❌ Réservation introuvable.\n");
            return;
        }
        
        System.out.println("\n" + reservation + "\n");
        
        System.out.println("Actions disponibles:");
        System.out.println("  1. Payer");
        System.out.println("  2. Annuler");
        System.out.println("  3. Modifier la date");
        System.out.println("  0. Retour");
        
        int choix = lireEntier("\nVotre choix: ");
        
        try {
            switch (choix) {
                case 1: // Payer
                    if (reservation.estPayee()) {
                        System.out.println("\n⚠️  Cette réservation est déjà payée.\n");
                    } else {
                        double montant = lireDouble("Montant à payer: ");
                        gestionnaireReservation.payerReservation(id, montant);
                        double monnaie = montant - reservation.getMontantTotal();
                        System.out.println("\n✅ Paiement effectué avec succès!");
                        if (monnaie > 0) {
                            System.out.printf("Monnaie à rendre: %.2f FCFA\n", monnaie);
                        }
                    }
                    break;
                    
                case 2: // Annuler
                    if (!reservation.peutEtreAnnulee()) {
                        System.out.println("\n⚠️  Cette réservation ne peut pas être annulée.\n");
                    } else {
                        System.out.println("Confirmer l'annulation? (oui/non): ");
                        if (scanner.nextLine().equalsIgnoreCase("oui")) {
                            gestionnaireReservation.annulerReservation(id);
                            System.out.println("\n✅ Réservation annulée avec succès!\n");
                        }
                    }
                    break;
                    
                case 3: // Modifier
                    if (!reservation.peutEtreModifiee()) {
                        System.out.println("\n⚠️  Cette réservation ne peut pas être modifiée.\n");
                    } else {
                        System.out.println("Nouvelle date (dans combien de jours?): ");
                        int jours = lireEntier("");
                        LocalDateTime nouvelleDate = LocalDateTime.now().plusDays(jours);
                        reservation.modifier(nouvelleDate);
                        System.out.println("\n✅ Réservation modifiée avec succès!\n");
                    }
                    break;
            }
            
        } catch (PaiementRefuseException | AnnulationImpossibleException e) {
            System.out.println("\n❌ " + e.getMessage() + "\n");
        }
    }
    
    /**
     * Afficher les clients
     */
    private static void afficherClients() {
        System.out.println("\n═══ LISTE DES CLIENTS ═══\n");
        
        List<Client> clients = gestionnaireClient.getTousLesClients();
        
        for (Client c : clients) {
            System.out.println(c);
        }
        
        System.out.println("\nTotal: " + clients.size() + " client(s)");
        System.out.println("Clients fidèles: " + gestionnaireClient.getNombreClientsFideles());
        System.out.println();
    }
    
    /**
     * Afficher les statistiques
     */
    private static void afficherStatistiques() {
        System.out.println("\n╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║                     STATISTIQUES                             ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝\n");
        
        System.out.println("📊 Réservations:");
        System.out.println("   • Total: " + gestionnaireReservation.getNombreReservations());
        System.out.println("   • Payées: " + gestionnaireReservation.getNombreReservationsPayees());
        System.out.printf("   • Chiffre d'affaire: %.2f FCFA\n", 
                         gestionnaireReservation.getChiffreAffaireTotal());
        
        System.out.println("\n📈 Par type:");
        Map<String, Long> stats = gestionnaireReservation.getStatistiquesParType();
        stats.forEach((type, count) -> 
            System.out.println("   • " + type + ": " + count)
        );
        
        System.out.println("\n👥 Clients:");
        System.out.println("   • Total: " + gestionnaireClient.getNombreClients());
        System.out.println("   • Fidèles: " + gestionnaireClient.getNombreClientsFideles());
        
        System.out.println("\n🏆 Top 3 clients:");
        List<Client> topClients = gestionnaireClient.getTopClients(3);
        for (int i = 0; i < topClients.size(); i++) {
            Client c = topClients.get(i);
            System.out.printf("   %d. %s - %.2f FCFA\n", 
                             i+1, c.getNomComplet(), c.getMontantTotalDepense());
        }
        System.out.println();
    }
    
    /**
     * Sélectionner un client
     */
    private static Client selectionnerClient() {
        System.out.println("\nClients disponibles:");
        List<Client> clients = gestionnaireClient.getTousLesClients();
        
        for (Client c : clients) {
            System.out.println("  " + c.getId() + ". " + c.getNomComplet() + 
                             (c.estClientFidele() ? " ⭐" : ""));
        }
        
        int id = lireEntier("\nID du client: ");
        return gestionnaireClient.getClient(id);
    }
    
    /**
     * Lire un entier
     */
    private static int lireEntier(String message) {
        System.out.print(message);
        while (!scanner.hasNextInt()) {
            System.out.print("Veuillez entrer un nombre valide: ");
            scanner.next();
        }
        int valeur = scanner.nextInt();
        scanner.nextLine(); // Vider le buffer
        return valeur;
    }
    
    /**
     * Lire un double
     */
    private static double lireDouble(String message) {
        System.out.print(message);
        while (!scanner.hasNextDouble()) {
            System.out.print("Veuillez entrer un nombre valide: ");
            scanner.next();
        }
        double valeur = scanner.nextDouble();
        scanner.nextLine();
        return valeur;
    }
    
    /**
     * Initialiser des données de démonstration
     */
    private static void initialiserDonnees() {
        // Créer des clients
        Client c1 = gestionnaireClient.creerClient("Ouedraogo", "Jean", 
                                                   "jean@email.com", "70123456");
        Client c2 = gestionnaireClient.creerClient("Kaboré", "Marie", 
                                                   "marie@email.com", "76234567");
        Client c3 = gestionnaireClient.creerClient("Sawadogo", "Paul", 
                                                   "paul@email.com", "78345678");
        
        // Créer quelques réservations de démonstration
        LocalDateTime dans7jours = LocalDateTime.now().plusDays(7);
        
        // Vol
        gestionnaireReservation.creerReservationVol(
            c1, dans7jours, dans7jours.plusHours(2),
            "Ouagadougou", "Paris", 1, "FL1234", "Air France", "ECONOMIQUE"
        );
        
        // Hôtel
        gestionnaireReservation.creerReservationHotel(
            c2, dans7jours, dans7jours.plusDays(3),
            "Hotel Azalaï", "Ouagadougou", "DOUBLE", 1, true, 4
        );
        
        // Événement
        gestionnaireReservation.creerReservationEvenement(
            c3, dans7jours, dans7jours.plusHours(3),
            "FESPACO 2026", "Ouagadougou", "CINEMA", 2, "NORMAL", 5000
        );
        
        // Rendre Paul fidèle en ajoutant des réservations fictives
        for (int i = 0; i < 5; i++) {
            ReservationBus res = gestionnaireReservation.creerReservationBus(
                c3, dans7jours.plusDays(i*30), dans7jours.plusDays(i*30+1),
                "Ouagadougou", "Bobo-Dioulasso", 1, "BUS10" + i, "TSR", "STANDARD"
            );
            res.setStatut(StatutReservation.PAYEE);
        }
    }
}
