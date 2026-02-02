package exceptions;

public class ReservationIndisponibleException extends Exception {
    public ReservationIndisponibleException(String message) {
        super(message);
    }
    
    /**
     * Constructeur avec message et cause
     * 
     * @param message Le message d'erreur
     * @param cause La cause de l'exception
     */
    public ReservationIndisponibleException(String message, Throwable cause) {
        super(message, cause);
    }
}
