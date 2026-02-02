package interfaces;

import exceptions.*;

public interface Payable {
    boolean payer(double montant) throws PaiementRefuseException;
    
    /**
     * Obtenir le montant total à payer
     * 
     * @return Le montant total
     */
    double getMontantTotal();
    
    /**
     * Vérifier si l'élément est payé
     * 
     * @return true si payé
     */
    boolean estPayee();
}
