package controllers;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import models.Client;
import services.*;
import java.util.Map;

/**
 * Contrôleur pour les statistiques
 */
public class StatistiquesController {
    
    private GestionnaireClient gestionnaireClient;
    private GestionnaireReservation gestionnaireReservation;
    
    public StatistiquesController(GestionnaireClient gc, GestionnaireReservation gr) {
        this.gestionnaireClient = gc;
        this.gestionnaireReservation = gr;
    }
    
    public VBox creerVue() {
        VBox container = new VBox(20);
        container.setPadding(new Insets(30));
        container.setStyle("-fx-background-color: #f5f7fa;");
        
        // Titre
        Label titre = new Label("📊 TABLEAU DE BORD");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 32));
        titre.setTextFill(Color.web("#667eea"));
        
        // Grille de statistiques
        GridPane grid = new GridPane();
        grid.setHgap(20);
        grid.setVgap(20);
        
        // Carte 1: Réservations
        int totalRes = gestionnaireReservation.getNombreReservations();
        int resPayees = gestionnaireReservation.getNombreReservationsPayees();
        VBox carteRes = creerCarte("🎫 Réservations", 
            String.valueOf(totalRes),
            String.format("%d payées", resPayees),
            "#667eea");
        
        // Carte 2: Chiffre d'affaire
        double ca = gestionnaireReservation.getChiffreAffaireTotal();
        VBox carteCA = creerCarte("💰 Chiffre d'Affaire", 
            String.format("%.0f", ca),
            "FCFA",
            "#28a745");
        
        // Carte 3: Clients
        int totalClients = gestionnaireClient.getNombreClients();
        int clientsFideles = gestionnaireClient.getNombreClientsFideles();
        VBox carteClients = creerCarte("👥 Clients", 
            String.valueOf(totalClients),
            String.format("%d fidèles ⭐", clientsFideles),
            "#ffc107");
        
        // Carte 4: Taux de paiement
        double tauxPaiement = totalRes > 0 ? 
            (resPayees * 100.0 / totalRes) : 0;
        VBox carteTaux = creerCarte("📈 Taux de Paiement", 
            String.format("%.1f%%", tauxPaiement),
            "des réservations",
            "#17a2b8");
        
        grid.add(carteRes, 0, 0);
        grid.add(carteCA, 1, 0);
        grid.add(carteClients, 0, 1);
        grid.add(carteTaux, 1, 1);
        
        // Section par type
        VBox sectionTypes = new VBox(15);
        sectionTypes.setPadding(new Insets(20));
        sectionTypes.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 10;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 2);"
        );
        
        Label titreTypes = new Label("📋 Réservations par Type");
        titreTypes.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        
        Map<String, Long> stats = gestionnaireReservation.getStatistiquesParType();
        
        VBox listeTypes = new VBox(10);
        stats.forEach((type, count) -> {
            HBox ligne = creerLigneType(type, count.intValue(), totalRes);
            listeTypes.getChildren().add(ligne);
        });
        
        sectionTypes.getChildren().addAll(titreTypes, listeTypes);
        
        // Top clients
        VBox sectionTopClients = new VBox(15);
        sectionTopClients.setPadding(new Insets(20));
        sectionTopClients.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 10;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 2);"
        );
        
        Label titreTop = new Label("🏆 Top 5 Clients");
        titreTop.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        
        VBox listeTopClients = new VBox(10);
        java.util.List<Client> topClients = gestionnaireClient.getTopClients(5);
        
        for (int i = 0; i < topClients.size(); i++) {
            Client c = topClients.get(i);
            HBox ligneClient = creerLigneClient(i + 1, c);
            listeTopClients.getChildren().add(ligneClient);
        }
        
        sectionTopClients.getChildren().addAll(titreTop, listeTopClients);
        
        container.getChildren().addAll(titre, grid, sectionTypes, sectionTopClients);
        
        return container;
    }
    
    private VBox creerCarte(String titre, String valeur, String sousTexte, String couleur) {
        VBox carte = new VBox(10);
        carte.setPrefSize(250, 150);
        carte.setPadding(new Insets(20));
        carte.setStyle(
            "-fx-background-color: " + couleur + ";" +
            "-fx-background-radius: 10;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 10, 0, 0, 3);"
        );
        
        Label labelTitre = new Label(titre);
        labelTitre.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        labelTitre.setTextFill(Color.WHITE);
        
        Label labelValeur = new Label(valeur);
        labelValeur.setFont(Font.font("Arial", FontWeight.BOLD, 42));
        labelValeur.setTextFill(Color.WHITE);
        
        Label labelSous = new Label(sousTexte);
        labelSous.setFont(Font.font("Arial", 14));
        labelSous.setTextFill(Color.web("rgba(255,255,255,0.8)"));
        
        carte.getChildren().addAll(labelTitre, labelValeur, labelSous);
        
        return carte;
    }
    
    private HBox creerLigneType(String type, int count, int total) {
        HBox ligne = new HBox(15);
        ligne.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        
        Label labelType = new Label(type);
        labelType.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        labelType.setPrefWidth(120);
        
        javafx.scene.control.ProgressBar barre = new javafx.scene.control.ProgressBar();
        double pourcentage = total > 0 ? (count * 1.0 / total) : 0;
        barre.setProgress(pourcentage);
        barre.setPrefWidth(200);
        
        Label labelCount = new Label(String.format("%d (%.1f%%)", count, pourcentage * 100));
        labelCount.setFont(Font.font("Arial", 12));
        
        ligne.getChildren().addAll(labelType, barre, labelCount);
        
        return ligne;
    }
    
    private HBox creerLigneClient(int position, Client client) {
        HBox ligne = new HBox(15);
        ligne.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        ligne.setPadding(new Insets(10));
        ligne.setStyle("-fx-background-color: #f8f9fa; -fx-background-radius: 5;");
        
        Label labelPos = new Label("#" + position);
        labelPos.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        labelPos.setPrefWidth(40);
        labelPos.setTextFill(Color.web("#667eea"));
        
        VBox infoClient = new VBox(3);
        
        Label labelNom = new Label(client.getNomComplet());
        labelNom.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        
        Label labelInfo = new Label(String.format(
            "%d réservation(s) • %.0f FCFA",
            client.getNombreReservations(),
            client.getMontantTotalDepense()
        ));
        labelInfo.setFont(Font.font("Arial", 11));
        labelInfo.setTextFill(Color.GRAY);
        
        infoClient.getChildren().addAll(labelNom, labelInfo);
        
        if (client.estClientFidele()) {
            Label fidele = new Label("⭐");
            fidele.setFont(Font.font(16));
            ligne.getChildren().addAll(labelPos, infoClient, 
                new Region(), fidele); // Region acts as spacer
            HBox.setHgrow(ligne.getChildren().get(2), Priority.ALWAYS);
        } else {
            ligne.getChildren().addAll(labelPos, infoClient);
        }
        
        return ligne;
    }
}
