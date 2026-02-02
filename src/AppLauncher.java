import ui.ReservationApp;
import javafx.application.Application;

public class AppLauncher {
    
    public static void main(String[] args) {
        // Vérifier si JavaFX est disponible
        try {
            // Tenter de charger JavaFX
            Class.forName("javafx.application.Application");
            
            // Si on arrive ici, JavaFX est disponible
            System.out.println("JavaFX détecté. Lancement de l'interface graphique...");
            Application.launch(ReservationApp.class, args);
            
        } catch (ClassNotFoundException e) {
            // JavaFX n'est pas disponible, utiliser l'interface console
            System.out.println("JavaFX non disponible. Lancement de l'interface console...");
            Main.main(args);
        } catch (Exception e) {
            // En cas d'autre erreur avec JavaFX, utiliser l'interface console
            System.out.println("Erreur avec JavaFX: " + e.getMessage());
            System.out.println("Basculement vers l'interface console...");
            Main.main(args);
        }
    }
}