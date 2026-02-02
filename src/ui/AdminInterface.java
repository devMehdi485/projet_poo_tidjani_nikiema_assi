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
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class AdminInterface {
    
    private Stage stage;
    private GestionnaireServices gestionnaireServices;
    private BorderPane mainLayout;
    
    public AdminInterface(Stage stage) {
        this.stage = stage;
        this.gestionnaireServices = GestionnaireServices.getInstance();
    }
    
    public void afficher() {
        mainLayout = new BorderPane();
        mainLayout.setPadding(new Insets(10));
        
        mainLayout.setTop(creerBarreNavigation());
        mainLayout.setCenter(creerPageAccueil());
        
        Scene scene = new Scene(mainLayout, 1200, 750);
        stage.setTitle("Espace Admin - Gestion des Services");
        stage.setScene(scene);
        stage.show();
    }
    
    private HBox creerBarreNavigation() {
        HBox navbar = new HBox(15);
        navbar.setPadding(new Insets(10));
        navbar.setAlignment(Pos.CENTER_LEFT);
        navbar.setStyle("-fx-background-color: #34495e; -fx-background-radius: 5;");
        
        Label titre = new Label("🔧 Admin - Gestion des Services");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        titre.setStyle("-fx-text-fill: white;");
        
        Button btnAccueil = new Button("🏠 Accueil");
        btnAccueil.setOnAction(e -> mainLayout.setCenter(creerPageAccueil()));
        styleButton(btnAccueil, "#3498db");
        
        Button btnVols = new Button("✈️ Gérer Vols");
        btnVols.setOnAction(e -> mainLayout.setCenter(creerPageGestionVols()));
        styleButton(btnVols, "#27ae60");
        
        Button btnHotels = new Button("🏨 Gérer Hôtels");
        btnHotels.setOnAction(e -> mainLayout.setCenter(creerPageGestionHotels()));
        styleButton(btnHotels, "#27ae60");
        
        Button btnEvenements = new Button("🎫 Gérer Événements");
        btnEvenements.setOnAction(e -> mainLayout.setCenter(creerPageGestionEvenements()));
        styleButton(btnEvenements, "#27ae60");
        
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        
        Button btnDeconnexion = new Button("🚪 Déconnexion");
        btnDeconnexion.setOnAction(e -> {
            LoginInterface login = new LoginInterface(stage, 
                new GestionnaireClient(), 
                new GestionnaireReservation(), 
                GestionnaireUtilisateur.getInstance());
            login.afficher();
        });
        styleButton(btnDeconnexion, "#e74c3c");
        
        navbar.getChildren().addAll(titre, btnAccueil, btnVols, btnHotels, btnEvenements, spacer, btnDeconnexion);
        return navbar;
    }
    
    private VBox creerPageAccueil() {
        VBox page = new VBox(20);
        page.setPadding(new Insets(30));
        page.setAlignment(Pos.TOP_CENTER);
        
        Label titre = new Label("Tableau de Bord Administrateur");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        
        GridPane stats = new GridPane();
        stats.setHgap(30);
        stats.setVgap(20);
        stats.setAlignment(Pos.CENTER);
        
        int nbVols = gestionnaireServices.getVolsDisponibles().size();
        int nbHotels = gestionnaireServices.getHotelsDisponibles().size();
        int nbEvenements = gestionnaireServices.getEvenementsDisponibles().size();
        
        VBox cardVols = creerCard("✈️ Vols Disponibles", String.valueOf(nbVols), "#3498db");
        VBox cardHotels = creerCard("🏨 Hôtels Disponibles", String.valueOf(nbHotels), "#2ecc71");
        VBox cardEvents = creerCard("🎫 Événements Disponibles", String.valueOf(nbEvenements), "#e67e22");
        
        stats.add(cardVols, 0, 0);
        stats.add(cardHotels, 1, 0);
        stats.add(cardEvents, 2, 0);
        
        Label info = new Label("Utilisez le menu ci-dessus pour gérer les services disponibles");
        info.setStyle("-fx-font-size: 14px; -fx-text-fill: #7f8c8d;");
        
        page.getChildren().addAll(titre, stats, info);
        return page;
    }
    
    private VBox creerCard(String titre, String valeur, String couleur) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(20));
        card.setAlignment(Pos.CENTER);
        card.setStyle("-fx-background-color: " + couleur + "; -fx-background-radius: 10; -fx-min-width: 200;");
        
        Label lblTitre = new Label(titre);
        lblTitre.setStyle("-fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold;");
        
        Label lblValeur = new Label(valeur);
        lblValeur.setStyle("-fx-text-fill: white; -fx-font-size: 36px; -fx-font-weight: bold;");
        
        card.getChildren().addAll(lblTitre, lblValeur);
        return card;
    }
    
    // ==================== GESTION DES VOLS ====================
    
    private VBox creerPageGestionVols() {
        VBox page = new VBox(20);
        page.setPadding(new Insets(20));
        
        Label titre = new Label("✈️ Gestion des Vols");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        
        Button btnAjouter = new Button("➕ Ajouter un Vol");
        btnAjouter.setOnAction(e -> afficherFormulaireAjoutVol());
        styleButton(btnAjouter, "#27ae60");
        
        TableView<VolDisponible> tableVols = creerTableVols();
        
        page.getChildren().addAll(titre, btnAjouter, tableVols);
        return page;
    }
    
    private TableView<VolDisponible> creerTableVols() {
        TableView<VolDisponible> table = new TableView<>();
        table.setItems(javafx.collections.FXCollections.observableArrayList(
            gestionnaireServices.getVolsDisponibles()));
        
        TableColumn<VolDisponible, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colId.setMinWidth(50);
        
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
        
        TableColumn<VolDisponible, Double> colPrixEco = new TableColumn<>("Prix Éco");
        colPrixEco.setCellValueFactory(new PropertyValueFactory<>("prixEconomique"));
        colPrixEco.setMinWidth(80);
        
        TableColumn<VolDisponible, Double> colPrixBus = new TableColumn<>("Prix Business");
        colPrixBus.setCellValueFactory(new PropertyValueFactory<>("prixBusiness"));
        colPrixBus.setMinWidth(100);
        
        TableColumn<VolDisponible, Integer> colPlaces = new TableColumn<>("Places");
        colPlaces.setCellValueFactory(new PropertyValueFactory<>("placesDisponibles"));
        colPlaces.setMinWidth(70);
        
        TableColumn<VolDisponible, Void> colAction = new TableColumn<>("Actions");
        colAction.setMinWidth(100);
        colAction.setCellFactory(param -> new TableCell<>() {
            private final Button btnSupprimer = new Button("🗑️");
            {
                styleButton(btnSupprimer, "#e74c3c");
                btnSupprimer.setOnAction(e -> {
                    VolDisponible vol = getTableView().getItems().get(getIndex());
                    gestionnaireServices.retirerVol(vol.getId());
                    mainLayout.setCenter(creerPageGestionVols());
                });
            }
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : btnSupprimer);
            }
        });
        
        table.getColumns().addAll(colId, colNumero, colDepart, colArrivee, colCompagnie, 
                                  colDate, colPrixEco, colPrixBus, colPlaces, colAction);
        return table;
    }
    
    private void afficherFormulaireAjoutVol() {
        Dialog<VolDisponible> dialog = new Dialog<>();
        dialog.setTitle("Ajouter un Vol");
        dialog.setHeaderText("Remplir les informations du vol");
        
        ButtonType btnAjouter = new ButtonType("Ajouter", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(btnAjouter, ButtonType.CANCEL);
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        
        TextField txtNumero = new TextField();
        TextField txtDepart = new TextField();
        TextField txtArrivee = new TextField();
        TextField txtCompagnie = new TextField();
        DatePicker dateDepart = new DatePicker();
        TextField txtHeureDepart = new TextField("10:00");
        DatePicker dateArrivee = new DatePicker();
        TextField txtHeureArrivee = new TextField("14:00");
        TextField txtPrixEco = new TextField();
        TextField txtPrixBusiness = new TextField();
        Spinner<Integer> spnPlaces = new Spinner<>(1, 500, 100);
        
        grid.add(new Label("N° Vol:"), 0, 0);
        grid.add(txtNumero, 1, 0);
        grid.add(new Label("Ville Départ:"), 0, 1);
        grid.add(txtDepart, 1, 1);
        grid.add(new Label("Ville Arrivée:"), 0, 2);
        grid.add(txtArrivee, 1, 2);
        grid.add(new Label("Compagnie:"), 0, 3);
        grid.add(txtCompagnie, 1, 3);
        grid.add(new Label("Date Départ:"), 0, 4);
        grid.add(dateDepart, 1, 4);
        grid.add(new Label("Heure Départ:"), 0, 5);
        grid.add(txtHeureDepart, 1, 5);
        grid.add(new Label("Date Arrivée:"), 0, 6);
        grid.add(dateArrivee, 1, 6);
        grid.add(new Label("Heure Arrivée:"), 0, 7);
        grid.add(txtHeureArrivee, 1, 7);
        grid.add(new Label("Prix Économique (€):"), 0, 8);
        grid.add(txtPrixEco, 1, 8);
        grid.add(new Label("Prix Business (€):"), 0, 9);
        grid.add(txtPrixBusiness, 1, 9);
        grid.add(new Label("Nombre de Places:"), 0, 10);
        grid.add(spnPlaces, 1, 10);
        
        dialog.getDialogPane().setContent(grid);
        
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == btnAjouter) {
                try {
                    LocalTime heureD = LocalTime.parse(txtHeureDepart.getText());
                    LocalTime heureA = LocalTime.parse(txtHeureArrivee.getText());
                    LocalDateTime dateTimeDepart = LocalDateTime.of(dateDepart.getValue(), heureD);
                    LocalDateTime dateTimeArrivee = LocalDateTime.of(dateArrivee.getValue(), heureA);
                    
                    VolDisponible vol = new VolDisponible(
                        gestionnaireServices.getProchainIdVol(),
                        txtDepart.getText(),
                        txtArrivee.getText(),
                        dateTimeDepart,
                        dateTimeArrivee,
                        txtCompagnie.getText(),
                        txtNumero.getText(),
                        Double.parseDouble(txtPrixEco.getText()),
                        Double.parseDouble(txtPrixBusiness.getText()),
                        spnPlaces.getValue()
                    );
                    return vol;
                } catch (Exception e) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Erreur");
                    alert.setContentText("Erreur dans les données: " + e.getMessage());
                    alert.showAndWait();
                    return null;
                }
            }
            return null;
        });
        
        dialog.showAndWait().ifPresent(vol -> {
            gestionnaireServices.ajouterVol(vol);
            mainLayout.setCenter(creerPageGestionVols());
        });
    }
    
    // ==================== GESTION DES HOTELS ====================
    
    private VBox creerPageGestionHotels() {
        VBox page = new VBox(20);
        page.setPadding(new Insets(20));
        
        Label titre = new Label("🏨 Gestion des Hôtels");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        
        Button btnAjouter = new Button("➕ Ajouter un Hôtel");
        btnAjouter.setOnAction(e -> afficherFormulaireAjoutHotel());
        styleButton(btnAjouter, "#27ae60");
        
        TableView<HotelDisponible> tableHotels = creerTableHotels();
        
        page.getChildren().addAll(titre, btnAjouter, tableHotels);
        return page;
    }
    
    private TableView<HotelDisponible> creerTableHotels() {
        TableView<HotelDisponible> table = new TableView<>();
        table.setItems(javafx.collections.FXCollections.observableArrayList(
            gestionnaireServices.getHotelsDisponibles()));
        
        TableColumn<HotelDisponible, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colId.setMinWidth(50);
        
        TableColumn<HotelDisponible, String> colNom = new TableColumn<>("Nom");
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colNom.setMinWidth(200);
        
        TableColumn<HotelDisponible, String> colVille = new TableColumn<>("Ville");
        colVille.setCellValueFactory(new PropertyValueFactory<>("ville"));
        colVille.setMinWidth(150);
        
        TableColumn<HotelDisponible, Integer> colEtoiles = new TableColumn<>("Étoiles");
        colEtoiles.setCellValueFactory(new PropertyValueFactory<>("nombreEtoiles"));
        colEtoiles.setMinWidth(80);
        
        TableColumn<HotelDisponible, Double> colPrix = new TableColumn<>("Prix/Nuit");
        colPrix.setCellValueFactory(new PropertyValueFactory<>("prixParNuit"));
        colPrix.setMinWidth(100);
        
        TableColumn<HotelDisponible, Boolean> colDejeuner = new TableColumn<>("Petit-déj");
        colDejeuner.setCellValueFactory(new PropertyValueFactory<>("petitDejeunerInclus"));
        colDejeuner.setMinWidth(100);
        
        TableColumn<HotelDisponible, Integer> colChambres = new TableColumn<>("Chambres");
        colChambres.setCellValueFactory(new PropertyValueFactory<>("chambresDisponibles"));
        colChambres.setMinWidth(80);
        
        TableColumn<HotelDisponible, Void> colAction = new TableColumn<>("Actions");
        colAction.setMinWidth(100);
        colAction.setCellFactory(param -> new TableCell<>() {
            private final Button btnSupprimer = new Button("🗑️");
            {
                styleButton(btnSupprimer, "#e74c3c");
                btnSupprimer.setOnAction(e -> {
                    HotelDisponible hotel = getTableView().getItems().get(getIndex());
                    gestionnaireServices.retirerHotel(hotel.getId());
                    mainLayout.setCenter(creerPageGestionHotels());
                });
            }
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : btnSupprimer);
            }
        });
        
        table.getColumns().addAll(colId, colNom, colVille, colEtoiles, colPrix, 
                                  colDejeuner, colChambres, colAction);
        return table;
    }
    
    private void afficherFormulaireAjoutHotel() {
        Dialog<HotelDisponible> dialog = new Dialog<>();
        dialog.setTitle("Ajouter un Hôtel");
        dialog.setHeaderText("Remplir les informations de l'hôtel");
        
        ButtonType btnAjouter = new ButtonType("Ajouter", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(btnAjouter, ButtonType.CANCEL);
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        
        TextField txtNom = new TextField();
        TextField txtVille = new TextField();
        Spinner<Integer> spnEtoiles = new Spinner<>(1, 5, 3);
        TextField txtPrix = new TextField();
        CheckBox chkDejeuner = new CheckBox();
        Spinner<Integer> spnChambres = new Spinner<>(1, 500, 50);
        
        grid.add(new Label("Nom de l'hôtel:"), 0, 0);
        grid.add(txtNom, 1, 0);
        grid.add(new Label("Ville:"), 0, 1);
        grid.add(txtVille, 1, 1);
        grid.add(new Label("Nombre d'étoiles:"), 0, 2);
        grid.add(spnEtoiles, 1, 2);
        grid.add(new Label("Prix par nuit (€):"), 0, 3);
        grid.add(txtPrix, 1, 3);
        grid.add(new Label("Petit-déjeuner inclus:"), 0, 4);
        grid.add(chkDejeuner, 1, 4);
        grid.add(new Label("Chambres disponibles:"), 0, 5);
        grid.add(spnChambres, 1, 5);
        
        dialog.getDialogPane().setContent(grid);
        
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == btnAjouter) {
                try {
                    HotelDisponible hotel = new HotelDisponible(
                        gestionnaireServices.getProchainIdHotel(),
                        txtNom.getText(),
                        txtVille.getText(),
                        spnEtoiles.getValue(),
                        Double.parseDouble(txtPrix.getText()),
                        chkDejeuner.isSelected(),
                        spnChambres.getValue()
                    );
                    return hotel;
                } catch (Exception e) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Erreur");
                    alert.setContentText("Erreur dans les données: " + e.getMessage());
                    alert.showAndWait();
                    return null;
                }
            }
            return null;
        });
        
        dialog.showAndWait().ifPresent(hotel -> {
            gestionnaireServices.ajouterHotel(hotel);
            mainLayout.setCenter(creerPageGestionHotels());
        });
    }
    
    // ==================== GESTION DES EVENEMENTS ====================
    
    private VBox creerPageGestionEvenements() {
        VBox page = new VBox(20);
        page.setPadding(new Insets(20));
        
        Label titre = new Label("🎫 Gestion des Événements");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        
        Button btnAjouter = new Button("➕ Ajouter un Événement");
        btnAjouter.setOnAction(e -> afficherFormulaireAjoutEvenement());
        styleButton(btnAjouter, "#27ae60");
        
        TableView<EvenementDisponible> tableEvents = creerTableEvenements();
        
        page.getChildren().addAll(titre, btnAjouter, tableEvents);
        return page;
    }
    
    private TableView<EvenementDisponible> creerTableEvenements() {
        TableView<EvenementDisponible> table = new TableView<>();
        table.setItems(javafx.collections.FXCollections.observableArrayList(
            gestionnaireServices.getEvenementsDisponibles()));
        
        TableColumn<EvenementDisponible, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colId.setMinWidth(50);
        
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
        
        TableColumn<EvenementDisponible, Double> colPrix = new TableColumn<>("Prix Billet");
        colPrix.setCellValueFactory(new PropertyValueFactory<>("prixBillet"));
        colPrix.setMinWidth(100);
        
        TableColumn<EvenementDisponible, Integer> colBillets = new TableColumn<>("Billets");
        colBillets.setCellValueFactory(new PropertyValueFactory<>("billetsDisponibles"));
        colBillets.setMinWidth(80);
        
        TableColumn<EvenementDisponible, Void> colAction = new TableColumn<>("Actions");
        colAction.setMinWidth(100);
        colAction.setCellFactory(param -> new TableCell<>() {
            private final Button btnSupprimer = new Button("🗑️");
            {
                styleButton(btnSupprimer, "#e74c3c");
                btnSupprimer.setOnAction(e -> {
                    EvenementDisponible event = getTableView().getItems().get(getIndex());
                    gestionnaireServices.retirerEvenement(event.getId());
                    mainLayout.setCenter(creerPageGestionEvenements());
                });
            }
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : btnSupprimer);
            }
        });
        
        table.getColumns().addAll(colId, colNom, colType, colLieu, colDate, 
                                  colPrix, colBillets, colAction);
        return table;
    }
    
    private void afficherFormulaireAjoutEvenement() {
        Dialog<EvenementDisponible> dialog = new Dialog<>();
        dialog.setTitle("Ajouter un Événement");
        dialog.setHeaderText("Remplir les informations de l'événement");
        
        ButtonType btnAjouter = new ButtonType("Ajouter", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(btnAjouter, ButtonType.CANCEL);
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        
        TextField txtNom = new TextField();
        TextField txtLieu = new TextField();
        ComboBox<String> cmbType = new ComboBox<>();
        cmbType.getItems().addAll("Concert", "Sport", "Conférence", "Théâtre", "Festival");
        cmbType.setValue("Concert");
        DatePicker dateEvent = new DatePicker();
        TextField txtHeure = new TextField("20:00");
        TextField txtPrix = new TextField();
        Spinner<Integer> spnBillets = new Spinner<>(1, 100000, 1000);
        
        grid.add(new Label("Nom de l'événement:"), 0, 0);
        grid.add(txtNom, 1, 0);
        grid.add(new Label("Type:"), 0, 1);
        grid.add(cmbType, 1, 1);
        grid.add(new Label("Lieu:"), 0, 2);
        grid.add(txtLieu, 1, 2);
        grid.add(new Label("Date:"), 0, 3);
        grid.add(dateEvent, 1, 3);
        grid.add(new Label("Heure:"), 0, 4);
        grid.add(txtHeure, 1, 4);
        grid.add(new Label("Prix du billet (€):"), 0, 5);
        grid.add(txtPrix, 1, 5);
        grid.add(new Label("Nombre de billets:"), 0, 6);
        grid.add(spnBillets, 1, 6);
        
        dialog.getDialogPane().setContent(grid);
        
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == btnAjouter) {
                try {
                    LocalTime heure = LocalTime.parse(txtHeure.getText());
                    LocalDateTime dateTime = LocalDateTime.of(dateEvent.getValue(), heure);
                    
                    EvenementDisponible event = new EvenementDisponible(
                        gestionnaireServices.getProchainIdEvenement(),
                        txtNom.getText(),
                        txtLieu.getText(),
                        dateTime,
                        cmbType.getValue(),
                        Double.parseDouble(txtPrix.getText()),
                        spnBillets.getValue()
                    );
                    return event;
                } catch (Exception e) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Erreur");
                    alert.setContentText("Erreur dans les données: " + e.getMessage());
                    alert.showAndWait();
                    return null;
                }
            }
            return null;
        });
        
        dialog.showAndWait().ifPresent(event -> {
            gestionnaireServices.ajouterEvenement(event);
            mainLayout.setCenter(creerPageGestionEvenements());
        });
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
