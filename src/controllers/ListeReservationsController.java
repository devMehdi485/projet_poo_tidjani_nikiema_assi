package controllers;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import models.*;
import services.GestionnaireReservation;
import exceptions.*;

/**
 * Contrôleur pour la liste des réservations
 */
public class ListeReservationsController {
    
    private GestionnaireReservation gestionnaireReservation;
    
    public ListeReservationsController(GestionnaireReservation gr) {
        this.gestionnaireReservation = gr;
    }
    
    public VBox creerVue() {
        VBox container = new VBox(20);
        container.setPadding(new Insets(30));
        container.setStyle("-fx-background-color: #f5f7fa;");
        
        // Titre
        Label titre = new Label("📋 TOUTES LES RÉSERVATIONS");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 32));
        titre.setTextFill(Color.web("#667eea"));
        
        // Tableau
        TableView<Reservation> table = new TableView<>();
        table.setStyle("-fx-background-color: white;");
        
        // Colonnes
        TableColumn<Reservation, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colId.setPrefWidth(50);
        
        TableColumn<Reservation, String> colType = new TableColumn<>("Type");
        colType.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(
                cellData.getValue().getTypeReservation()
            )
        );
        colType.setPrefWidth(150);
        
        TableColumn<Reservation, String> colClient = new TableColumn<>("Client");
        colClient.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(
                cellData.getValue().getClient().getNomComplet()
            )
        );
        colClient.setPrefWidth(200);
        
        TableColumn<Reservation, String> colDetails = new TableColumn<>("Détails");
        colDetails.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(
                cellData.getValue().getDetailsReservation()
            )
        );
        colDetails.setPrefWidth(350);
        
        TableColumn<Reservation, Double> colMontant = new TableColumn<>("Montant");
        colMontant.setCellValueFactory(new PropertyValueFactory<>("montantTotal"));
        colMontant.setPrefWidth(120);
        colMontant.setCellFactory(col -> new TableCell<Reservation, Double>() {
            @Override
            protected void updateItem(Double montant, boolean empty) {
                super.updateItem(montant, empty);
                if (empty || montant == null) {
                    setText(null);
                } else {
                    setText(String.format("%.0f FCFA", montant));
                }
            }
        });
        
        TableColumn<Reservation, StatutReservation> colStatut = new TableColumn<>("Statut");
        colStatut.setCellValueFactory(new PropertyValueFactory<>("statut"));
        colStatut.setPrefWidth(120);
        colStatut.setCellFactory(col -> new TableCell<Reservation, StatutReservation>() {
            @Override
            protected void updateItem(StatutReservation statut, boolean empty) {
                super.updateItem(statut, empty);
                if (empty || statut == null) {
                    setText(null);
                    setStyle("");
                } else {
                    setText(statut.toString());
                    switch (statut) {
                        case PAYEE:
                            setStyle("-fx-background-color: #d4edda; -fx-text-fill: #155724;");
                            break;
                        case CONFIRMEE:
                            setStyle("-fx-background-color: #d1ecf1; -fx-text-fill: #0c5460;");
                            break;
                        case ANNULEE:
                            setStyle("-fx-background-color: #f8d7da; -fx-text-fill: #721c24;");
                            break;
                        default:
                            setStyle("-fx-background-color: #fff3cd; -fx-text-fill: #856404;");
                    }
                }
            }
        });
        
        table.getColumns().addAll(colId, colType, colClient, colDetails, colMontant, colStatut);
        table.getItems().addAll(gestionnaireReservation.getToutesLesReservations());
        
        // Boutons d'action
        HBox boutons = new HBox(15);
        boutons.setPadding(new Insets(15, 0, 0, 0));
        
        Button btnPayer = new Button("💳 Payer");
        btnPayer.setStyle(
            "-fx-background-color: #28a745;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 14px;" +
            "-fx-padding: 10 20;" +
            "-fx-cursor: hand;"
        );
        
        Button btnAnnuler = new Button("✗ Annuler");
        btnAnnuler.setStyle(
            "-fx-background-color: #dc3545;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 14px;" +
            "-fx-padding: 10 20;" +
            "-fx-cursor: hand;"
        );
        
        Button btnDetails = new Button("ℹ️ Détails");
        btnDetails.setStyle(
            "-fx-background-color: #17a2b8;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 14px;" +
            "-fx-padding: 10 20;" +
            "-fx-cursor: hand;"
        );
        
        boutons.getChildren().addAll(btnPayer, btnAnnuler, btnDetails);
        
        // Actions des boutons
        btnPayer.setOnAction(e -> {
            Reservation selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                payerReservation(selected, table);
            } else {
                showError("Veuillez sélectionner une réservation");
            }
        });
        
        btnAnnuler.setOnAction(e -> {
            Reservation selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                annulerReservation(selected, table);
            } else {
                showError("Veuillez sélectionner une réservation");
            }
        });
        
        btnDetails.setOnAction(e -> {
            Reservation selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                afficherDetails(selected);
            } else {
                showError("Veuillez sélectionner une réservation");
            }
        });
        
        container.getChildren().addAll(titre, table, boutons);
        
        return container;
    }
    
    private void payerReservation(Reservation reservation, TableView<Reservation> table) {
        if (reservation.estPayee()) {
            showError("Cette réservation est déjà payée");
            return;
        }
        
        TextInputDialog dialog = new TextInputDialog(
            String.format("%.0f", reservation.getMontantTotal())
        );
        dialog.setTitle("Paiement");
        dialog.setHeaderText("Payer la réservation #" + reservation.getId());
        dialog.setContentText("Montant:");
        
        dialog.showAndWait().ifPresent(montantStr -> {
            try {
                double montant = Double.parseDouble(montantStr);
                gestionnaireReservation.payerReservation(reservation.getId(), montant);
                
                double monnaie = montant - reservation.getMontantTotal();
                String message = "Paiement effectué avec succès!";
                if (monnaie > 0) {
                    message += String.format("\nMonnaie: %.0f FCFA", monnaie);
                }
                
                showSuccess(message);
                table.refresh();
                
            } catch (NumberFormatException e) {
                showError("Montant invalide");
            } catch (PaiementRefuseException e) {
                showError(e.getMessage());
            }
        });
    }
    
    private void annulerReservation(Reservation reservation, TableView<Reservation> table) {
        if (!reservation.peutEtreAnnulee()) {
            showError("Cette réservation ne peut pas être annulée");
            return;
        }
        
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirmation");
        confirm.setHeaderText("Annuler la réservation?");
        confirm.setContentText("Êtes-vous sûr de vouloir annuler cette réservation?");
        
        confirm.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    gestionnaireReservation.annulerReservation(reservation.getId());
                    showSuccess("Réservation annulée avec succès");
                    table.refresh();
                } catch (AnnulationImpossibleException e) {
                    showError(e.getMessage());
                }
            }
        });
    }
    
    private void afficherDetails(Reservation reservation) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Détails de la réservation");
        alert.setHeaderText("Réservation #" + reservation.getId());
        alert.setContentText(reservation.toString());
        alert.showAndWait();
    }
    
    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    private void showSuccess(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Succès");
        alert.setContentText(message);
        alert.showAndWait();
    }
}
