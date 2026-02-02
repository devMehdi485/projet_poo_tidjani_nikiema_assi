package controllers;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import models.*;
import services.*;
import java.time.LocalDateTime;

/**
 * Contrôleur pour le formulaire de réservation de vol
 */
public class FormulaireVolController {
    
    private GestionnaireClient gestionnaireClient;
    private GestionnaireReservation gestionnaireReservation;
    
    public FormulaireVolController(GestionnaireClient gc, GestionnaireReservation gr) {
        this.gestionnaireClient = gc;
        this.gestionnaireReservation = gr;
    }
    
    public VBox creerFormulaire() {
        VBox container = new VBox(20);
        container.setPadding(new Insets(30));
        container.setStyle("-fx-background-color: #f5f7fa;");
        
        // Titre
        Label titre = new Label("✈️ RÉSERVATION DE VOL");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 32));
        titre.setTextFill(Color.web("#667eea"));
        
        // Formulaire
        GridPane form = new GridPane();
        form.setHgap(15);
        form.setVgap(15);
        form.setPadding(new Insets(20));
        form.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 10;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 2);"
        );
        
        // Client
        Label lblClient = new Label("Client:");
        lblClient.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        ComboBox<Client> cmbClient = new ComboBox<>();
        cmbClient.getItems().addAll(gestionnaireClient.getTousLesClients());
        cmbClient.setPrefWidth(300);
        cmbClient.setPromptText("Sélectionner un client");
        
        // Ville de départ
        Label lblDepart = new Label("Ville de départ:");
        lblDepart.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        TextField txtDepart = new TextField();
        txtDepart.setPromptText("Ex: Ouagadougou");
        txtDepart.setPrefWidth(300);
        
        // Ville d'arrivée
        Label lblArrivee = new Label("Ville d'arrivée:");
        lblArrivee.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        TextField txtArrivee = new TextField();
        txtArrivee.setPromptText("Ex: Paris");
        txtArrivee.setPrefWidth(300);
        
        // Compagnie
        Label lblCompagnie = new Label("Compagnie aérienne:");
        lblCompagnie.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        ComboBox<String> cmbCompagnie = new ComboBox<>();
        cmbCompagnie.getItems().addAll(
            "Air France", "Air Burkina", "Brussels Airlines", 
            "Turkish Airlines", "Royal Air Maroc"
        );
        cmbCompagnie.setPrefWidth(300);
        cmbCompagnie.setPromptText("Choisir une compagnie");
        
        // Classe
        Label lblClasse = new Label("Classe:");
        lblClasse.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        ComboBox<String> cmbClasse = new ComboBox<>();
        cmbClasse.getItems().addAll("ECONOMIQUE", "AFFAIRES", "PREMIERE");
        cmbClasse.setValue("ECONOMIQUE");
        cmbClasse.setPrefWidth(300);
        
        // Nombre de places
        Label lblPlaces = new Label("Nombre de places:");
        lblPlaces.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        Spinner<Integer> spnPlaces = new Spinner<>(1, 10, 1);
        spnPlaces.setPrefWidth(150);
        
        // Ajouter au formulaire
        int row = 0;
        form.add(lblClient, 0, row);
        form.add(cmbClient, 1, row);
        
        row++;
        form.add(lblDepart, 0, row);
        form.add(txtDepart, 1, row);
        
        row++;
        form.add(lblArrivee, 0, row);
        form.add(txtArrivee, 1, row);
        
        row++;
        form.add(lblCompagnie, 0, row);
        form.add(cmbCompagnie, 1, row);
        
        row++;
        form.add(lblClasse, 0, row);
        form.add(cmbClasse, 1, row);
        
        row++;
        form.add(lblPlaces, 0, row);
        form.add(spnPlaces, 1, row);
        
        // Boutons
        HBox boutons = new HBox(15);
        boutons.setAlignment(Pos.CENTER);
        boutons.setPadding(new Insets(20, 0, 0, 0));
        
        Button btnValider = new Button("✓ Réserver");
        btnValider.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        btnValider.setPrefWidth(150);
        btnValider.setStyle(
            "-fx-background-color: #667eea;" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 5;" +
            "-fx-cursor: hand;"
        );
        
        Button btnAnnuler = new Button("✗ Annuler");
        btnAnnuler.setFont(Font.font("Arial", 14));
        btnAnnuler.setPrefWidth(150);
        btnAnnuler.setStyle(
            "-fx-background-color: #e0e0e0;" +
            "-fx-text-fill: #333;" +
            "-fx-background-radius: 5;" +
            "-fx-cursor: hand;"
        );
        
        boutons.getChildren().addAll(btnValider, btnAnnuler);
        
        // Action du bouton Valider
        btnValider.setOnAction(e -> {
            if (validerFormulaire(cmbClient, txtDepart, txtArrivee, cmbCompagnie)) {
                Client client = cmbClient.getValue();
                String depart = txtDepart.getText();
                String arrivee = txtArrivee.getText();
                String compagnie = cmbCompagnie.getValue();
                String classe = cmbClasse.getValue();
                int places = spnPlaces.getValue();
                
                LocalDateTime dateDebut = LocalDateTime.now().plusDays(7);
                LocalDateTime dateFin = dateDebut.plusHours(2);
                String numeroVol = "FL" + (int)(Math.random() * 9000 + 1000);
                
                ReservationVol reservation = gestionnaireReservation.creerReservationVol(
                    client, dateDebut, dateFin, depart, arrivee, places,
                    numeroVol, compagnie, classe
                );
                
                afficherConfirmation(reservation);
            }
        });
        
        container.getChildren().addAll(titre, form, boutons);
        
        return container;
    }
    
    private boolean validerFormulaire(ComboBox<Client> client, TextField depart, 
                                      TextField arrivee, ComboBox<String> compagnie) {
        if (client.getValue() == null) {
            afficherErreur("Veuillez sélectionner un client");
            return false;
        }
        if (depart.getText().trim().isEmpty()) {
            afficherErreur("Veuillez entrer une ville de départ");
            return false;
        }
        if (arrivee.getText().trim().isEmpty()) {
            afficherErreur("Veuillez entrer une ville d'arrivée");
            return false;
        }
        if (compagnie.getValue() == null) {
            afficherErreur("Veuillez sélectionner une compagnie");
            return false;
        }
        return true;
    }
    
    private void afficherErreur(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText("Formulaire incomplet");
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    private void afficherConfirmation(ReservationVol reservation) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Réservation créée");
        alert.setHeaderText("✓ Vol réservé avec succès!");
        alert.setContentText(String.format(
            "Client: %s\n" +
            "Vol: %s → %s\n" +
            "N° Vol: %s\n" +
            "Places: %d\n" +
            "Montant: %.2f FCFA\n\n" +
            "%s",
            reservation.getClient().getNomComplet(),
            reservation.getVilleDepart(),
            reservation.getVilleArrivee(),
            reservation.getNumeroVol(),
            reservation.getNombrePlaces(),
            reservation.getMontantTotal(),
            reservation.getClient().estClientFidele() ? 
                "🌟 Réduction fidélité appliquée!" : ""
        ));
        alert.showAndWait();
    }
}
