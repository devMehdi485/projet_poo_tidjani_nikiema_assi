package ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import models.*;
import services.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class ClientInterface {
    
    private Stage stage;
    private String nomClient;
    private GestionnaireClient gestionnaireClient;
    private GestionnaireReservation gestionnaireReservation;
    private GestionnaireServices gestionnaireServices;
    private Client clientActuel;
    private BorderPane mainLayout;
    
    public ClientInterface(Stage stage, String nomClient) {
        this.stage = stage;
        this.nomClient = nomClient;
        this.gestionnaireClient = new GestionnaireClient();
        this.gestionnaireReservation = new GestionnaireReservation();
        this.gestionnaireServices = GestionnaireServices.getInstance();
        
        // Trouver le client par son nom
        this.clientActuel = null;
        for (Client c : gestionnaireClient.getClients()) {
            if (c.getNom().equals(nomClient)) {
                this.clientActuel = c;
                break;
            }
        }
        if (this.clientActuel == null) {
            // Créer un client temporaire si non trouvé
            this.clientActuel = new Client(1, nomClient, nomClient, "temp@email.com", "000");
        }
    }
    
    public void afficher() {
        mainLayout = new BorderPane();
        mainLayout.setPadding(new Insets(10));
        
        mainLayout.setTop(creerBarreNavigation());
        mainLayout.setCenter(creerPageAccueil());
        
        Scene scene = new Scene(mainLayout, 1200, 750);
        stage.setTitle("Espace Client - " + nomClient);
        stage.setScene(scene);
        stage.show();
    }
    
    private HBox creerBarreNavigation() {
        HBox navbar = new HBox(15);
        navbar.setPadding(new Insets(10));
        navbar.setAlignment(Pos.CENTER_LEFT);
        navbar.setStyle("-fx-background-color: #2c3e50; -fx-background-radius: 5;");
        
        Label titre = new Label("🌍 Système de Réservation");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        titre.setStyle("-fx-text-fill: white;");
        
        Button btnAccueil = new Button("🏠 Accueil");
        btnAccueil.setOnAction(e -> mainLayout.setCenter(creerPageAccueil()));
        styleButton(btnAccueil, "#3498db");
        
        Button btnVols = new Button("✈️ Réserver un Vol");
        btnVols.setOnAction(e -> mainLayout.setCenter(creerPageReservationVols()));
        styleButton(btnVols, "#27ae60");
        
        Button btnHotels = new Button("🏨 Réserver un Hôtel");
        btnHotels.setOnAction(e -> mainLayout.setCenter(creerPageReservationHotels()));
        styleButton(btnHotels, "#27ae60");
        
        Button btnEvenements = new Button("🎫 Réserver un Événement");
        btnEvenements.setOnAction(e -> mainLayout.setCenter(creerPageReservationEvenements()));
        styleButton(btnEvenements, "#27ae60");
        
        Button btnHistorique = new Button("📋 Mon Historique");
        btnHistorique.setOnAction(e -> mainLayout.setCenter(creerPageHistorique()));
        styleButton(btnHistorique, "#e67e22");
        
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        
        Label lblClient = new Label("👤 " + nomClient);
        lblClient.setStyle("-fx-text-fill: white; -fx-font-size: 14px;");
        
        Button btnDeconnexion = new Button("🚪 Déconnexion");
        btnDeconnexion.setOnAction(e -> {
            LoginInterface login = new LoginInterface(stage, 
                new GestionnaireClient(), 
                new GestionnaireReservation(), 
                GestionnaireUtilisateur.getInstance());
            login.afficher();
        });
        styleButton(btnDeconnexion, "#e74c3c");
        
        navbar.getChildren().addAll(titre, btnAccueil, btnVols, btnHotels, btnEvenements, 
                                    btnHistorique, spacer, lblClient, btnDeconnexion);
        return navbar;
    }
    
    private VBox creerPageAccueil() {
        VBox page = new VBox(30);
        page.setPadding(new Insets(30));
        page.setAlignment(Pos.TOP_CENTER);
        
        Label titre = new Label("Bienvenue " + nomClient + " !");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 32));
        
        Label sousTitre = new Label("Découvrez nos services disponibles");
        sousTitre.setFont(Font.font("Arial", 18));
        sousTitre.setStyle("-fx-text-fill: #7f8c8d;");
        
        GridPane stats = new GridPane();
        stats.setHgap(30);
        stats.setVgap(20);
        stats.setAlignment(Pos.CENTER);
        
        int nbVols = gestionnaireServices.getVolsDisponibles().size();
        int nbHotels = gestionnaireServices.getHotelsDisponibles().size();
        int nbEvenements = gestionnaireServices.getEvenementsDisponibles().size();
        int nbReservations = (int) gestionnaireReservation.getReservations().stream()
            .filter(r -> r.getClient().getNom().equals(nomClient))
            .count();
        
        VBox cardVols = creerCard("✈️ Vols", String.valueOf(nbVols) + " disponibles", "#3498db");
        VBox cardHotels = creerCard("🏨 Hôtels", String.valueOf(nbHotels) + " disponibles", "#2ecc71");
        VBox cardEvents = creerCard("🎫 Événements", String.valueOf(nbEvenements) + " disponibles", "#e67e22");
        VBox cardReservs = creerCard("📋 Mes Réservations", String.valueOf(nbReservations), "#9b59b6");
        
        stats.add(cardVols, 0, 0);
        stats.add(cardHotels, 1, 0);
        stats.add(cardEvents, 2, 0);
        stats.add(cardReservs, 3, 0);
        
        page.getChildren().addAll(titre, sousTitre, stats);
        return page;
    }
    
    private VBox creerCard(String titre, String valeur, String couleur) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(20));
        card.setAlignment(Pos.CENTER);
        card.setStyle("-fx-background-color: " + couleur + "; -fx-background-radius: 10; -fx-min-width: 180;");
        
        Label lblTitre = new Label(titre);
        lblTitre.setStyle("-fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold;");
        
        Label lblValeur = new Label(valeur);
        lblValeur.setStyle("-fx-text-fill: white; -fx-font-size: 24px; -fx-font-weight: bold;");
        
        card.getChildren().addAll(lblTitre, lblValeur);
        return card;
    }
    
    // ==================== RESERVATION DES VOLS ====================
    
    private VBox creerPageReservationVols() {
        VBox page = new VBox(20);
        page.setPadding(new Insets(20));
        
        Label titre = new Label("✈️ Vols Disponibles");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        
        TableView<VolDisponible> tableVols = creerTableVolsDisponibles();
        
        page.getChildren().addAll(titre, tableVols);
        return page;
    }
    
    private TableView<VolDisponible> creerTableVolsDisponibles() {
        TableView<VolDisponible> table = new TableView<>();
        table.setItems(javafx.collections.FXCollections.observableArrayList(
            gestionnaireServices.getVolsDisponibles()));
        
        TableColumn<VolDisponible, String> colNumero = new TableColumn<>("N° Vol");
        colNumero.setCellValueFactory(new PropertyValueFactory<>("numeroVol"));
        colNumero.setMinWidth(80);
        
        TableColumn<VolDisponible, String> colDepart = new TableColumn<>("Départ");
        colDepart.setCellValueFactory(new PropertyValueFactory<>("villeDepart"));
        colDepart.setMinWidth(100);
        
        TableColumn<VolDisponible, String> colArrivee = new TableColumn<>("Arrivée");
        colArrivee.setCellValueFactory(new PropertyValueFactory<>("villeArrivee"));
        colArrivee.setMinWidth(100);
        
        TableColumn<VolDisponible, String> colCompagnie = new TableColumn<>("Compagnie");
        colCompagnie.setCellValueFactory(new PropertyValueFactory<>("compagnie"));
        colCompagnie.setMinWidth(120);
        
        TableColumn<VolDisponible, LocalDateTime> colDate = new TableColumn<>("Date Départ");
        colDate.setCellValueFactory(new PropertyValueFactory<>("dateDepart"));
        colDate.setMinWidth(150);
        
        TableColumn<VolDisponible, Double> colPrixEco = new TableColumn<>("Prix Éco (€)");
        colPrixEco.setCellValueFactory(new PropertyValueFactory<>("prixEconomique"));
        colPrixEco.setMinWidth(100);
        
        TableColumn<VolDisponible, Double> colPrixBus = new TableColumn<>("Prix Business (€)");
        colPrixBus.setCellValueFactory(new PropertyValueFactory<>("prixBusiness"));
        colPrixBus.setMinWidth(120);
        
        TableColumn<VolDisponible, Integer> colPlaces = new TableColumn<>("Places");
        colPlaces.setCellValueFactory(new PropertyValueFactory<>("placesDisponibles"));
        colPlaces.setMinWidth(70);
        
        TableColumn<VolDisponible, Void> colAction = new TableColumn<>("Action");
        colAction.setMinWidth(150);
        colAction.setCellFactory(param -> new TableCell<>() {
            private final Button btnReserver = new Button("Réserver");
            {
                styleButton(btnReserver, "#27ae60");
                btnReserver.setOnAction(e -> {
                    VolDisponible vol = getTableView().getItems().get(getIndex());
                    afficherDialogueReservationVol(vol);
                });
            }
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : btnReserver);
            }
        });
        
        table.getColumns().addAll(colNumero, colDepart, colArrivee, colCompagnie, 
                                  colDate, colPrixEco, colPrixBus, colPlaces, colAction);
        return table;
    }
    
    private void afficherDialogueReservationVol(VolDisponible vol) {
        Dialog<String> dialog = new Dialog<>();
        dialog.setTitle("Réserver un Vol");
        dialog.setHeaderText("Vol " + vol.getNumeroVol() + " : " + vol.getVilleDepart() + " → " + vol.getVilleArrivee());
        
        ButtonType btnConfirmer = new ButtonType("Confirmer", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(btnConfirmer, ButtonType.CANCEL);
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        
        ComboBox<String> cmbClasse = new ComboBox<>();
        cmbClasse.getItems().addAll("Economique", "Business");
        cmbClasse.setValue("Economique");
        
        Label lblPrix = new Label();
        cmbClasse.setOnAction(e -> {
            double prix = cmbClasse.getValue().equals("Economique") ? 
                         vol.getPrixEconomique() : vol.getPrixBusiness();
            lblPrix.setText(String.format("%.2f €", prix));
        });
        cmbClasse.fireEvent(new javafx.event.ActionEvent());
        
        grid.add(new Label("Classe:"), 0, 0);
        grid.add(cmbClasse, 1, 0);
        grid.add(new Label("Prix:"), 0, 1);
        grid.add(lblPrix, 1, 1);
        grid.add(new Label("Date départ:"), 0, 2);
        grid.add(new Label(vol.getDateDepart().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))), 1, 2);
        grid.add(new Label("Date arrivée:"), 0, 3);
        grid.add(new Label(vol.getDateArrivee().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))), 1, 3);
        
        dialog.getDialogPane().setContent(grid);
        
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == btnConfirmer) {
                return cmbClasse.getValue();
            }
            return null;
        });
        
        dialog.showAndWait().ifPresent(classe -> {
            try {
                ReservationVol reservation = new ReservationVol(
                    gestionnaireReservation.getProchainId(),
                    clientActuel,
                    vol.getDateDepart(),
                    vol.getDateArrivee(),
                    vol.getVilleDepart(),
                    vol.getVilleArrivee(),
                    1, // nombre de places
                    vol.getNumeroVol(),
                    vol.getCompagnie(),
                    classe
                );
                
                gestionnaireReservation.creerReservation(reservation);
                vol.setPlacesDisponibles(vol.getPlacesDisponibles() - 1);
                
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Réservation confirmée");
                alert.setHeaderText("Vol réservé avec succès !");
                alert.setContentText(String.format("Réservation #%d\nMontant: %.2f €", 
                                                  reservation.getId(), reservation.calculerMontant()));
                alert.showAndWait();
                
                mainLayout.setCenter(creerPageHistorique());
            } catch (Exception e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Erreur");
                alert.setContentText("Erreur lors de la réservation: " + e.getMessage());
                alert.showAndWait();
            }
        });
    }
    
    // ==================== RESERVATION DES HOTELS ====================
    
    private VBox creerPageReservationHotels() {
        VBox page = new VBox(20);
        page.setPadding(new Insets(20));
        
        Label titre = new Label("🏨 Hôtels Disponibles");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        
        TableView<HotelDisponible> tableHotels = creerTableHotelsDisponibles();
        
        page.getChildren().addAll(titre, tableHotels);
        return page;
    }
    
    private TableView<HotelDisponible> creerTableHotelsDisponibles() {
        TableView<HotelDisponible> table = new TableView<>();
        table.setItems(javafx.collections.FXCollections.observableArrayList(
            gestionnaireServices.getHotelsDisponibles()));
        
        TableColumn<HotelDisponible, String> colNom = new TableColumn<>("Nom");
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colNom.setMinWidth(200);
        
        TableColumn<HotelDisponible, String> colVille = new TableColumn<>("Ville");
        colVille.setCellValueFactory(new PropertyValueFactory<>("ville"));
        colVille.setMinWidth(150);
        
        TableColumn<HotelDisponible, Integer> colEtoiles = new TableColumn<>("Étoiles");
        colEtoiles.setCellValueFactory(new PropertyValueFactory<>("nombreEtoiles"));
        colEtoiles.setMinWidth(80);
        
        TableColumn<HotelDisponible, Double> colPrix = new TableColumn<>("Prix/Nuit (€)");
        colPrix.setCellValueFactory(new PropertyValueFactory<>("prixParNuit"));
        colPrix.setMinWidth(120);
        
        TableColumn<HotelDisponible, Boolean> colDejeuner = new TableColumn<>("Petit-déj");
        colDejeuner.setCellValueFactory(new PropertyValueFactory<>("petitDejeunerInclus"));
        colDejeuner.setMinWidth(100);
        
        TableColumn<HotelDisponible, Integer> colChambres = new TableColumn<>("Chambres");
        colChambres.setCellValueFactory(new PropertyValueFactory<>("chambresDisponibles"));
        colChambres.setMinWidth(80);
        
        TableColumn<HotelDisponible, Void> colAction = new TableColumn<>("Action");
        colAction.setMinWidth(150);
        colAction.setCellFactory(param -> new TableCell<>() {
            private final Button btnReserver = new Button("Réserver");
            {
                styleButton(btnReserver, "#27ae60");
                btnReserver.setOnAction(e -> {
                    HotelDisponible hotel = getTableView().getItems().get(getIndex());
                    afficherDialogueReservationHotel(hotel);
                });
            }
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : btnReserver);
            }
        });
        
        table.getColumns().addAll(colNom, colVille, colEtoiles, colPrix, 
                                  colDejeuner, colChambres, colAction);
        return table;
    }
    
    private void afficherDialogueReservationHotel(HotelDisponible hotel) {
        Dialog<String> dialog = new Dialog<>();
        dialog.setTitle("Réserver un Hôtel");
        dialog.setHeaderText(hotel.getNom() + " - " + hotel.getVille());
        
        ButtonType btnConfirmer = new ButtonType("Confirmer", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(btnConfirmer, ButtonType.CANCEL);
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        
        DatePicker dateArrivee = new DatePicker(LocalDate.now().plusDays(1));
        DatePicker dateDepart = new DatePicker(LocalDate.now().plusDays(3));
        Spinner<Integer> spnChambres = new Spinner<>(1, 10, 1);
        Label lblPrixTotal = new Label();
        
        Runnable updatePrix = () -> {
            try {
                long nuits = ChronoUnit.DAYS.between(dateArrivee.getValue(), dateDepart.getValue());
                if (nuits > 0) {
                    double total = nuits * spnChambres.getValue() * hotel.getPrixParNuit();
                    lblPrixTotal.setText(String.format("%.2f € (%d nuits × %d chambres)", 
                                                      total, nuits, spnChambres.getValue()));
                }
            } catch (Exception e) {}
        };
        
        dateArrivee.setOnAction(e -> updatePrix.run());
        dateDepart.setOnAction(e -> updatePrix.run());
        spnChambres.valueProperty().addListener((obs, old, newVal) -> updatePrix.run());
        updatePrix.run();
        
        grid.add(new Label("Date d'arrivée:"), 0, 0);
        grid.add(dateArrivee, 1, 0);
        grid.add(new Label("Date de départ:"), 0, 1);
        grid.add(dateDepart, 1, 1);
        grid.add(new Label("Nombre de chambres:"), 0, 2);
        grid.add(spnChambres, 1, 2);
        grid.add(new Label("Prix par nuit:"), 0, 3);
        grid.add(new Label(String.format("%.2f €", hotel.getPrixParNuit())), 1, 3);
        grid.add(new Label("Étoiles:"), 0, 4);
        grid.add(new Label("⭐".repeat(hotel.getNombreEtoiles())), 1, 4);
        grid.add(new Label("Petit-déjeuner:"), 0, 5);
        grid.add(new Label(hotel.isPetitDejeunerInclus() ? "Inclus" : "Non inclus"), 1, 5);
        grid.add(new Label("Prix total:"), 0, 6);
        grid.add(lblPrixTotal, 1, 6);
        
        dialog.getDialogPane().setContent(grid);
        
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == btnConfirmer) {
                long nuits = ChronoUnit.DAYS.between(dateArrivee.getValue(), dateDepart.getValue());
                if (nuits <= 0) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setContentText("La date de départ doit être après la date d'arrivée");
                    alert.showAndWait();
                    return null;
                }
                return "OK";
            }
            return null;
        });
        
        dialog.showAndWait().ifPresent(result -> {
            try {
                LocalDateTime dateRes = LocalDateTime.now();
                LocalDateTime dateArr = dateArrivee.getValue().atStartOfDay();
                LocalDateTime dateDep = dateDepart.getValue().atStartOfDay();
                long nuits = ChronoUnit.DAYS.between(dateArrivee.getValue(), dateDepart.getValue());
                
                ReservationHotel reservation = new ReservationHotel(
                    gestionnaireReservation.getProchainId(),
                    clientActuel,
                    dateArr,
                    dateDep,
                    hotel.getNom(),
                    hotel.getVille(),
                    "DOUBLE", // type de chambre par défaut
                    spnChambres.getValue(),
                    hotel.isPetitDejeunerInclus(),
                    hotel.getNombreEtoiles()
                );
                
                gestionnaireReservation.creerReservation(reservation);
                hotel.setChambresDisponibles(hotel.getChambresDisponibles() - spnChambres.getValue());
                
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Réservation confirmée");
                alert.setHeaderText("Hôtel réservé avec succès !");
                alert.setContentText(String.format("Réservation #%d\n%d nuits\nMontant: %.2f €", 
                                                  reservation.getId(), nuits, reservation.calculerMontant()));
                alert.showAndWait();
                
                mainLayout.setCenter(creerPageHistorique());
            } catch (Exception e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Erreur");
                alert.setContentText("Erreur lors de la réservation: " + e.getMessage());
                alert.showAndWait();
            }
        });
    }
    
    // ==================== RESERVATION DES EVENEMENTS ====================
    
    private VBox creerPageReservationEvenements() {
        VBox page = new VBox(20);
        page.setPadding(new Insets(20));
        
        Label titre = new Label("🎫 Événements Disponibles");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        
        TableView<EvenementDisponible> tableEvents = creerTableEvenementsDisponibles();
        
        page.getChildren().addAll(titre, tableEvents);
        return page;
    }
    
    private TableView<EvenementDisponible> creerTableEvenementsDisponibles() {
        TableView<EvenementDisponible> table = new TableView<>();
        table.setItems(javafx.collections.FXCollections.observableArrayList(
            gestionnaireServices.getEvenementsDisponibles()));
        
        TableColumn<EvenementDisponible, String> colNom = new TableColumn<>("Nom");
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colNom.setMinWidth(200);
        
        TableColumn<EvenementDisponible, String> colType = new TableColumn<>("Type");
        colType.setCellValueFactory(new PropertyValueFactory<>("type"));
        colType.setMinWidth(120);
        
        TableColumn<EvenementDisponible, String> colLieu = new TableColumn<>("Lieu");
        colLieu.setCellValueFactory(new PropertyValueFactory<>("lieu"));
        colLieu.setMinWidth(150);
        
        TableColumn<EvenementDisponible, LocalDateTime> colDate = new TableColumn<>("Date");
        colDate.setCellValueFactory(new PropertyValueFactory<>("dateEvenement"));
        colDate.setMinWidth(150);
        
        TableColumn<EvenementDisponible, Double> colPrix = new TableColumn<>("Prix Billet (€)");
        colPrix.setCellValueFactory(new PropertyValueFactory<>("prixBillet"));
        colPrix.setMinWidth(120);
        
        TableColumn<EvenementDisponible, Integer> colBillets = new TableColumn<>("Billets");
        colBillets.setCellValueFactory(new PropertyValueFactory<>("billetsDisponibles"));
        colBillets.setMinWidth(80);
        
        TableColumn<EvenementDisponible, Void> colAction = new TableColumn<>("Action");
        colAction.setMinWidth(150);
        colAction.setCellFactory(param -> new TableCell<>() {
            private final Button btnReserver = new Button("Réserver");
            {
                styleButton(btnReserver, "#27ae60");
                btnReserver.setOnAction(e -> {
                    EvenementDisponible event = getTableView().getItems().get(getIndex());
                    afficherDialogueReservationEvenement(event);
                });
            }
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : btnReserver);
            }
        });
        
        table.getColumns().addAll(colNom, colType, colLieu, colDate, 
                                  colPrix, colBillets, colAction);
        return table;
    }
    
    private void afficherDialogueReservationEvenement(EvenementDisponible event) {
        Dialog<Integer> dialog = new Dialog<>();
        dialog.setTitle("Réserver un Événement");
        dialog.setHeaderText(event.getNom() + " [" + event.getType() + "]");
        
        ButtonType btnConfirmer = new ButtonType("Confirmer", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(btnConfirmer, ButtonType.CANCEL);
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        
        Spinner<Integer> spnBillets = new Spinner<>(1, Math.min(10, event.getBilletsDisponibles()), 1);
        Label lblPrixTotal = new Label();
        
        spnBillets.valueProperty().addListener((obs, old, newVal) -> {
            double total = newVal * event.getPrixBillet();
            lblPrixTotal.setText(String.format("%.2f € (%d × %.2f €)", 
                                              total, newVal, event.getPrixBillet()));
        });
        spnBillets.increment(0);
        
        grid.add(new Label("Lieu:"), 0, 0);
        grid.add(new Label(event.getLieu()), 1, 0);
        grid.add(new Label("Date:"), 0, 1);
        grid.add(new Label(event.getDateEvenement().format(
            DateTimeFormatter.ofPattern("dd/MM/yyyy à HH:mm"))), 1, 1);
        grid.add(new Label("Prix unitaire:"), 0, 2);
        grid.add(new Label(String.format("%.2f €", event.getPrixBillet())), 1, 2);
        grid.add(new Label("Nombre de billets:"), 0, 3);
        grid.add(spnBillets, 1, 3);
        grid.add(new Label("Prix total:"), 0, 4);
        grid.add(lblPrixTotal, 1, 4);
        
        dialog.getDialogPane().setContent(grid);
        
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == btnConfirmer) {
                return spnBillets.getValue();
            }
            return null;
        });
        
        dialog.showAndWait().ifPresent(nbBillets -> {
            try {
                ReservationEvenement reservation = new ReservationEvenement(
                    gestionnaireReservation.getProchainId(),
                    clientActuel,
                    LocalDateTime.now(),
                    event.getDateEvenement(),
                    event.getNom(),
                    event.getLieu(),
                    event.getType(),
                    nbBillets,
                    "Aucune",
                    event.getPrixBillet()
                );
                
                gestionnaireReservation.creerReservation(reservation);
                event.setBilletsDisponibles(event.getBilletsDisponibles() - nbBillets);
                
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Réservation confirmée");
                alert.setHeaderText("Événement réservé avec succès !");
                alert.setContentText(String.format("Réservation #%d\n%d billets\nMontant: %.2f €", 
                                                  reservation.getId(), nbBillets, reservation.calculerMontant()));
                alert.showAndWait();
                
                mainLayout.setCenter(creerPageHistorique());
            } catch (Exception e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Erreur");
                alert.setContentText("Erreur lors de la réservation: " + e.getMessage());
                alert.showAndWait();
            }
        });
    }
    
    // ==================== HISTORIQUE ====================
    
    private VBox creerPageHistorique() {
        VBox page = new VBox(20);
        page.setPadding(new Insets(20));
        
        Label titre = new Label("📋 Mon Historique de Réservations");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        
        TableView<Reservation> tableHistorique = creerTableHistorique();
        
        Label lblTotal = new Label();
        double total = gestionnaireReservation.getReservations().stream()
            .filter(r -> r.getClient().getNom().equals(nomClient))
            .mapToDouble(Reservation::calculerMontant)
            .sum();
        lblTotal.setText(String.format("Total dépensé: %.2f €", total));
        lblTotal.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        
        page.getChildren().addAll(titre, tableHistorique, lblTotal);
        return page;
    }
    
    private TableView<Reservation> creerTableHistorique() {
        TableView<Reservation> table = new TableView<>();
        table.setItems(javafx.collections.FXCollections.observableArrayList(
            gestionnaireReservation.getReservations().stream()
                .filter(r -> r.getClient().getNom().equals(nomClient))
                .collect(java.util.stream.Collectors.toList())));
        
        TableColumn<Reservation, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colId.setMinWidth(50);
        
        TableColumn<Reservation, String> colType = new TableColumn<>("Type");
        colType.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setText(null);
                } else {
                    Reservation res = getTableView().getItems().get(getIndex());
                    String type = res.getClass().getSimpleName().replace("Reservation", "");
                    setText(type);
                }
            }
        });
        colType.setMinWidth(100);
        
        TableColumn<Reservation, LocalDateTime> colDate = new TableColumn<>("Date Réservation");
        colDate.setCellValueFactory(new PropertyValueFactory<>("dateReservation"));
        colDate.setMinWidth(150);
        
        TableColumn<Reservation, String> colStatut = new TableColumn<>("Statut");
        colStatut.setCellValueFactory(new PropertyValueFactory<>("statut"));
        colStatut.setMinWidth(100);
        
        TableColumn<Reservation, Double> colMontant = new TableColumn<>("Montant (€)");
        colMontant.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(Double item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setText(null);
                } else {
                    Reservation res = getTableView().getItems().get(getIndex());
                    setText(String.format("%.2f", res.calculerMontant()));
                }
            }
        });
        colMontant.setMinWidth(100);
        
        TableColumn<Reservation, String> colDetails = new TableColumn<>("Détails");
        colDetails.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setText(null);
                } else {
                    Reservation res = getTableView().getItems().get(getIndex());
                    if (res instanceof ReservationVol vol) {
                        setText(vol.getVilleDepart() + " → " + vol.getVilleArrivee() + 
                               " (" + vol.getClasseVol() + ")");
                    } else if (res instanceof ReservationHotel hotel) {
                        setText(hotel.getNomHotel() + " - " + hotel.getVille() + 
                               " (" + hotel.getNombreChambres() + " ch)");
                    } else if (res instanceof ReservationEvenement event) {
                        setText(event.getNomEvenement() + " - " + event.getLieu() + 
                               " (" + event.getNombreBillets() + " billets)");
                    } else {
                        setText("-");
                    }
                }
            }
        });
        colDetails.setMinWidth(300);
        
        table.getColumns().addAll(colId, colType, colDate, colStatut, colMontant, colDetails);
        return table;
    }
    
    private void styleButton(Button button, String couleur) {
        button.setStyle(
            "-fx-background-color: " + couleur + ";" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;" +
            "-fx-padding: 8 15;" +
            "-fx-background-radius: 5;" +
            "-fx-cursor: hand;"
        );
        
        button.setOnMouseEntered(e -> button.setOpacity(0.8));
        button.setOnMouseExited(e -> button.setOpacity(1.0));
    }
}
