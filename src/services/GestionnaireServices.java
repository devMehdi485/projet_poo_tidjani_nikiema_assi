package services;

import models.*;
import java.util.*;
import java.time.LocalDateTime;

public class GestionnaireServices {
    private static GestionnaireServices instance;
    private List<VolDisponible> volsDisponibles;
    private List<HotelDisponible> hotelsDisponibles;
    private List<EvenementDisponible> evenementsDisponibles;
    private int prochainIdVol = 1;
    private int prochainIdHotel = 1;
    private int prochainIdEvenement = 1;

    private GestionnaireServices() {
        volsDisponibles = new ArrayList<>();
        hotelsDisponibles = new ArrayList<>();
        evenementsDisponibles = new ArrayList<>();
        initialiserServicesPredefinies();
    }

    public static GestionnaireServices getInstance() {
        if (instance == null) {
            instance = new GestionnaireServices();
        }
        return instance;
    }

    private void initialiserServicesPredefinies() {
        // Ajouter quelques vols par défaut
        ajouterVol(new VolDisponible(prochainIdVol++, "Paris", "New York",
            LocalDateTime.of(2026, 3, 15, 10, 0),
            LocalDateTime.of(2026, 3, 15, 18, 30),
            "Air France", "AF001", 450.0, 1200.0, 150));

        ajouterVol(new VolDisponible(prochainIdVol++, "Paris", "Tokyo",
            LocalDateTime.of(2026, 4, 20, 14, 0),
            LocalDateTime.of(2026, 4, 21, 9, 0),
            "Japan Airlines", "JL456", 800.0, 2500.0, 200));

        ajouterVol(new VolDisponible(prochainIdVol++, "Lyon", "Barcelone",
            LocalDateTime.of(2026, 3, 10, 8, 30),
            LocalDateTime.of(2026, 3, 10, 10, 0),
            "Vueling", "VY8201", 80.0, 250.0, 100));

        // Ajouter quelques hôtels par défaut
        ajouterHotel(new HotelDisponible(prochainIdHotel++, "Hotel Luxe Paris",
            "Paris", 5, 250.0, true, 50));

        ajouterHotel(new HotelDisponible(prochainIdHotel++, "Beach Resort",
            "Nice", 4, 150.0, true, 80));

        ajouterHotel(new HotelDisponible(prochainIdHotel++, "City Center Hotel",
            "Lyon", 3, 90.0, false, 120));

        // Ajouter quelques événements par défaut
        ajouterEvenement(new EvenementDisponible(prochainIdEvenement++,
            "Concert de Rock", "Paris Bercy",
            LocalDateTime.of(2026, 5, 15, 20, 0),
            "Concert", 75.0, 5000));

        ajouterEvenement(new EvenementDisponible(prochainIdEvenement++,
            "Match PSG vs OM", "Parc des Princes",
            LocalDateTime.of(2026, 3, 25, 21, 0),
            "Sport", 120.0, 48000));

        ajouterEvenement(new EvenementDisponible(prochainIdEvenement++,
            "Conférence Tech 2026", "Lyon Convention Center",
            LocalDateTime.of(2026, 6, 10, 9, 0),
            "Conférence", 200.0, 500));
    }

    // === GESTION DES VOLS ===
    public void ajouterVol(VolDisponible vol) {
        volsDisponibles.add(vol);
    }

    public void retirerVol(int idVol) {
        volsDisponibles.removeIf(v -> v.getId() == idVol);
    }

    public List<VolDisponible> getVolsDisponibles() {
        return new ArrayList<>(volsDisponibles);
    }

    public VolDisponible getVolParId(int id) {
        return volsDisponibles.stream()
            .filter(v -> v.getId() == id)
            .findFirst()
            .orElse(null);
    }

    public int getProchainIdVol() {
        return prochainIdVol++;
    }

    // === GESTION DES HOTELS ===
    public void ajouterHotel(HotelDisponible hotel) {
        hotelsDisponibles.add(hotel);
    }

    public void retirerHotel(int idHotel) {
        hotelsDisponibles.removeIf(h -> h.getId() == idHotel);
    }

    public List<HotelDisponible> getHotelsDisponibles() {
        return new ArrayList<>(hotelsDisponibles);
    }

    public HotelDisponible getHotelParId(int id) {
        return hotelsDisponibles.stream()
            .filter(h -> h.getId() == id)
            .findFirst()
            .orElse(null);
    }

    public int getProchainIdHotel() {
        return prochainIdHotel++;
    }

    // === GESTION DES EVENEMENTS ===
    public void ajouterEvenement(EvenementDisponible evenement) {
        evenementsDisponibles.add(evenement);
    }

    public void retirerEvenement(int idEvenement) {
        evenementsDisponibles.removeIf(e -> e.getId() == idEvenement);
    }

    public List<EvenementDisponible> getEvenementsDisponibles() {
        return new ArrayList<>(evenementsDisponibles);
    }

    public EvenementDisponible getEvenementParId(int id) {
        return evenementsDisponibles.stream()
            .filter(e -> e.getId() == id)
            .findFirst()
            .orElse(null);
    }

    public int getProchainIdEvenement() {
        return prochainIdEvenement++;
    }
}
