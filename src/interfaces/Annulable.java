package interfaces;

import exceptions.*;
import java.time.LocalDateTime;

public interface Annulable {
    boolean annuler() throws AnnulationImpossibleException;
    
    /**
     * Vérifier si l'élément peut être annulé
     * 
     * @return true si annulable
     */
    boolean peutEtreAnnulee();
}
