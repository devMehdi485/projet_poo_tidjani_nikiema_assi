package controllers;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import models.Client;
import services.GestionnaireClient;

/**
 * Contrôleur pour la liste des clients
 */
public class ListeClientsController {
    
    private GestionnaireClient gestionnaireClient;
    
    public ListeClientsController(GestionnaireClient gc) {
        this.gestionnaireClient = gc;
    }
    
    public VBox creerVue() {
        VBox container = new VBox(20);
        container.setPadding(new Insets(30));
        container.setStyle("-fx-background-color: #f5f7fa;");
        
        // Titre
        Label titre = new Label("👥 LISTE DES CLIENTS");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 32));
        titre.setTextFill(Color.web("#667eea"));
        
        // ListView
        ListView<Client> listView = new ListView<>();
        listView.getItems().addAll(gestionnaireClient.getTousLesClients());
        listView.setPrefHeight(500);
        
        listView.setCellFactory(lv -> new ListCell<Client>() {
            @Override
            protected void updateItem(Client client, boolean empty) {
                super.updateItem(client, empty);
                if (empty || client == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    VBox cellContent = new VBox(5);
                    cellContent.setPadding(new Insets(10));
                    
                    Label nomLabel = new Label(client.getNomComplet());
                    nomLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
                    
                    Label infoLabel = new Label(String.format(
                        "📧 %s | 📞 %s | 🎫 %d réservation(s) | 💰 %.0f FCFA",
                        client.getEmail(),
                        client.getTelephone(),
                        client.getNombreReservations(),
                        client.getMontantTotalDepense()
                    ));
                    infoLabel.setFont(Font.font("Arial", 12));
                    
                    if (client.estClientFidele()) {
                        Label fideleLabel = new Label("⭐ CLIENT FIDÈLE");
                        fideleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 11));
                        fideleLabel.setTextFill(Color.web("#ffd700"));
                        cellContent.getChildren().add(fideleLabel);
                    }
                    
                    cellContent.getChildren().addAll(nomLabel, infoLabel);
                    setGraphic(cellContent);
                }
            }
        });
        
        // Statistiques
        HBox stats = new HBox(30);
        stats.setPadding(new Insets(15));
        stats.setStyle("-fx-background-color: white; -fx-background-radius: 10;");
        
        VBox totalBox = creerStatBox("Total", 
            String.valueOf(gestionnaireClient.getNombreClients()), "#667eea");
        VBox fidelesBox = creerStatBox("Clients Fidèles", 
            String.valueOf(gestionnaireClient.getNombreClientsFideles()), "#28a745");
        
        stats.getChildren().addAll(totalBox, fidelesBox);
        
        container.getChildren().addAll(titre, stats, listView);
        
        return container;
    }
    
    private VBox creerStatBox(String label, String value, String color) {
        VBox box = new VBox(5);
        box.setAlignment(javafx.geometry.Pos.CENTER);
        
        Label valueLabel = new Label(value);
        valueLabel.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        valueLabel.setTextFill(Color.web(color));
        
        Label labelLabel = new Label(label);
        labelLabel.setFont(Font.font("Arial", 14));
        
        box.getChildren().addAll(valueLabel, labelLabel);
        
        return box;
    }
}
