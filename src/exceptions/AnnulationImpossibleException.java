package exceptions;

public class AnnulationImpossibleException extends Exception {
    public AnnulationImpossibleException(String message) {
        super(message);
    }
    
    /**
     * Constructeur avec message et cause
     * 
     * @param message Le message d'erreur
     * @param cause La cause de l'exception
     */
    public AnnulationImpossibleException(String message, Throwable cause) {
        super(message, cause);
    }
}
