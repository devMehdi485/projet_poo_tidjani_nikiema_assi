package exceptions;

public class PaiementRefuseException extends Exception {
    public PaiementRefuseException(String message) {
        super(message);
    }
    
    /**
     * Constructeur avec message et cause
     * 
     * @param message Le message d'erreur
     * @param cause La cause de l'exception
     */
    public PaiementRefuseException(String message, Throwable cause) {
        super(message, cause);
    }
}
