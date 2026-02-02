package interfaces;

import exceptions.*;
import java.time.LocalDateTime;

public interface Modifiable {
    boolean modifier(LocalDateTime nouvelleDate) throws AnnulationImpossibleException;
    
    /**
     * Vérifier si l'élément peut être modifié
     * 
     * @return true si modifiable
     */
    boolean peutEtreModifiee();
}
