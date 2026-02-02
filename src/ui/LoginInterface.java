package ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import models.*;
import services.*;

public class LoginInterface {
    
    private Stage stage;
    private GestionnaireClient gestionnaireClient;
    private GestionnaireReservation gestionnaireReservation;
    private GestionnaireUtilisateur gestionnaireUtilisateur;
    
    public LoginInterface(Stage stage, GestionnaireClient gc, GestionnaireReservation gr, GestionnaireUtilisateur gu) {
        this.stage = stage;
        this.gestionnaireClient = gc;
        this.gestionnaireReservation = gr;
        this.gestionnaireUtilisateur = gu;
    }
    
    /**
     * Afficher l'interface de connexion
     */
    public void afficher() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #3498db, #2c3e50);");
        
        VBox centerBox = new VBox(30);
        centerBox.setAlignment(Pos.CENTER);
        centerBox.setPadding(new Insets(50));
        
        // Titre principal
        VBox header = new VBox(10);
        header.setAlignment(Pos.CENTER);
        
        Label titre = new Label("🏢 Système de Réservation");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        titre.setStyle("-fx-text-fill: white;");
        
        Label sousTitre = new Label("Transport • Hôtel • Événements");
        sousTitre.setFont(Font.font("Arial", 18));
        sousTitre.setStyle("-fx-text-fill: #ecf0f1;");
        
        header.getChildren().addAll(titre, sousTitre);
        
        // Panneau de connexion
        VBox panneauConnexion = creerPanneauConnexion();
        
        // Panneau d'inscription
        VBox panneauInscription = creerPanneauInscription();
        
        // TabPane pour alterner entre connexion et inscription
        TabPane tabPane = new TabPane();
        tabPane.setStyle("-fx-background-color: white;");
        tabPane.setMaxWidth(500);
        
        Tab tabConnexion = new Tab("🔑 Connexion", panneauConnexion);
        tabConnexion.setClosable(false);
        
        Tab tabInscription = new Tab("📝 Créer un compte", panneauInscription);
        tabInscription.setClosable(false);
        
        tabPane.getTabs().addAll(tabConnexion, tabInscription);
        
        centerBox.getChildren().addAll(header, tabPane);
        
        root.setCenter(centerBox);
        
        Scene scene = new Scene(root, 900, 650);
        try {
            scene.getStylesheets().add(getClass().getResource("/css/style.css").toExternalForm());
        } catch (Exception e) {
            // Style CSS non trouvé
        }
        
        stage.setTitle("Système de Réservation - Connexion");
        stage.setScene(scene);
        stage.show();
    }
    
    /**
     * Créer le panneau de connexion
     */
    private VBox creerPanneauConnexion() {
        VBox panel = new VBox(20);
        panel.setPadding(new Insets(30));
        panel.setAlignment(Pos.CENTER);
        panel.setStyle("-fx-background-color: white;");
        
        Label lblInstruction = new Label("Entrez votre nom pour vous connecter");
        lblInstruction.setFont(Font.font("Arial", 14));
        lblInstruction.setStyle("-fx-text-fill: #7f8c8d;");
        
        TextField txtNom = new TextField();
        txtNom.setPromptText("Nom d'utilisateur");
        txtNom.setMaxWidth(350);
        txtNom.setPrefHeight(40);
        txtNom.setStyle("-fx-font-size: 14;");
        
        // Boutons de connexion
        HBox boutonsConnexion = new HBox(15);
        boutonsConnexion.setAlignment(Pos.CENTER);
        
        Button btnClient = new Button("👤 Client");
        btnClient.setPrefSize(160, 50);
        btnClient.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; " +
                          "-fx-font-size: 16; -fx-font-weight: bold; -fx-background-radius: 8;");
        btnClient.setOnMouseEntered(e -> btnClient.setStyle("-fx-background-color: #2980b9; -fx-text-fill: white; " +
                                                            "-fx-font-size: 16; -fx-font-weight: bold; -fx-background-radius: 8;"));
        btnClient.setOnMouseExited(e -> btnClient.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; " +
                                                           "-fx-font-size: 16; -fx-font-weight: bold; -fx-background-radius: 8;"));
        
        Button btnAdmin = new Button("🔧 Admin");
        btnAdmin.setPrefSize(160, 50);
        btnAdmin.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; " +
                         "-fx-font-size: 16; -fx-font-weight: bold; -fx-background-radius: 8;");
        btnAdmin.setOnMouseEntered(e -> btnAdmin.setStyle("-fx-background-color: #c0392b; -fx-text-fill: white; " +
                                                          "-fx-font-size: 16; -fx-font-weight: bold; -fx-background-radius: 8;"));
        btnAdmin.setOnMouseExited(e -> btnAdmin.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; " +
                                                         "-fx-font-size: 16; -fx-font-weight: bold; -fx-background-radius: 8;"));
        
        boutonsConnexion.getChildren().addAll(btnClient, btnAdmin);
        
        // Actions des boutons
        btnClient.setOnAction(e -> {
            String nom = txtNom.getText().trim();
            if (nom.isEmpty()) {
                afficherErreur("Veuillez entrer votre nom");
                return;
            }
            
            if (gestionnaireUtilisateur.seConnecter(nom)) {
                Utilisateur user = gestionnaireUtilisateur.getUtilisateurCourant();
                if (user.estClient()) {
                    // Ouvrir interface client
                    new ClientInterface(stage, user.getNom()).afficher();
                } else {
                    afficherErreur("Ce compte n'est pas un compte client");
                    gestionnaireUtilisateur.seDeconnecter();
                }
            } else {
                afficherErreur("Compte introuvable. Veuillez créer un compte.");
            }
        });
        
        btnAdmin.setOnAction(e -> {
            String nom = txtNom.getText().trim();
            if (nom.isEmpty()) {
                afficherErreur("Veuillez entrer votre nom");
                return;
            }
            
            if (gestionnaireUtilisateur.seConnecter(nom)) {
                Utilisateur user = gestionnaireUtilisateur.getUtilisateurCourant();
                if (user.estAdmin()) {
                    // Ouvrir interface admin
                    new AdminInterface(stage).afficher();
                } else {
                    afficherErreur("Ce compte n'est pas un compte administrateur");
                    gestionnaireUtilisateur.seDeconnecter();
                }
            } else {
                afficherErreur("Compte administrateur introuvable");
            }
        });
        
        // Permettre l'appui sur Entrée pour se connecter
        txtNom.setOnAction(e -> btnClient.fire());
        
        Separator separator = new Separator();
        separator.setMaxWidth(350);
        
        Label lblInfo = new Label("💡 Admin par défaut: \"admin\"");
        lblInfo.setStyle("-fx-text-fill: #95a5a6; -fx-font-size: 12;");
        
        panel.getChildren().addAll(lblInstruction, txtNom, boutonsConnexion, separator, lblInfo);
        
        return panel;
    }
    
    /**
     * Créer le panneau d'inscription
     */
    private VBox creerPanneauInscription() {
        VBox panel = new VBox(15);
        panel.setPadding(new Insets(30));
        panel.setAlignment(Pos.CENTER);
        panel.setStyle("-fx-background-color: white;");
        
        Label lblInstruction = new Label("Créer un nouveau compte client");
        lblInstruction.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        lblInstruction.setStyle("-fx-text-fill: #2c3e50;");
        
        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(15);
        form.setAlignment(Pos.CENTER);
        form.setMaxWidth(400);
        
        Label lblNom = new Label("Nom:");
        TextField txtNom = new TextField();
        txtNom.setPromptText("");
        txtNom.setPrefWidth(250);
        
        Label lblPrenom = new Label("Prénom:");
        TextField txtPrenom = new TextField();
        txtPrenom.setPromptText("");
        txtPrenom.setPrefWidth(250);
        
        Label lblEmail = new Label("Email:");
        TextField txtEmail = new TextField();
        txtEmail.setPromptText("");
        txtEmail.setPrefWidth(250);
        
        Label lblTelephone = new Label("Téléphone:");
        TextField txtTelephone = new TextField();
        txtTelephone.setPromptText("");
        txtTelephone.setPrefWidth(250);
        
        form.add(lblNom, 0, 0);
        form.add(txtNom, 1, 0);
        form.add(lblPrenom, 0, 1);
        form.add(txtPrenom, 1, 1);
        form.add(lblEmail, 0, 2);
        form.add(txtEmail, 1, 2);
        form.add(lblTelephone, 0, 3);
        form.add(txtTelephone, 1, 3);
        
        Button btnCreer = new Button("✅ Créer mon compte");
        btnCreer.setPrefSize(200, 45);
        btnCreer.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; " +
                         "-fx-font-size: 16; -fx-font-weight: bold; -fx-background-radius: 8;");
        btnCreer.setOnMouseEntered(e -> btnCreer.setStyle("-fx-background-color: #229954; -fx-text-fill: white; " +
                                                          "-fx-font-size: 16; -fx-font-weight: bold; -fx-background-radius: 8;"));
        btnCreer.setOnMouseExited(e -> btnCreer.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; " +
                                                         "-fx-font-size: 16; -fx-font-weight: bold; -fx-background-radius: 8;"));
        
        btnCreer.setOnAction(e -> {
            String nom = txtNom.getText().trim();
            String prenom = txtPrenom.getText().trim();
            String email = txtEmail.getText().trim();
            String telephone = txtTelephone.getText().trim();
            
            if (nom.isEmpty() || prenom.isEmpty() || email.isEmpty() || telephone.isEmpty()) {
                afficherErreur("Veuillez remplir tous les champs");
                return;
            }
            
            if (gestionnaireUtilisateur.nomExiste(nom)) {
                afficherErreur("Ce nom d'utilisateur existe déjà");
                return;
            }
            
            // Créer le client
            Client client = gestionnaireClient.creerClient(nom, prenom, email, telephone);
            
            // Créer l'utilisateur
            gestionnaireUtilisateur.creerClient(nom, client);
            
            afficherSucces("Compte créé avec succès! Vous pouvez maintenant vous connecter.");
            
            // Réinitialiser le formulaire
            txtNom.clear();
            txtPrenom.clear();
            txtEmail.clear();
            txtTelephone.clear();
        });
        
        Label lblNote = new Label("ℹ️ Votre nom sera votre identifiant de connexion");
        lblNote.setStyle("-fx-text-fill: #7f8c8d; -fx-font-size: 12; -fx-font-style: italic;");
        lblNote.setWrapText(true);
        lblNote.setMaxWidth(350);
        lblNote.setAlignment(Pos.CENTER);
        
        panel.getChildren().addAll(lblInstruction, form, btnCreer, lblNote);
        
        return panel;
    }
    
    /**
     * Afficher un message d'erreur
     */
    private void afficherErreur(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    /**
     * Afficher un message de succès
     */
    private void afficherSucces(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Succès");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
