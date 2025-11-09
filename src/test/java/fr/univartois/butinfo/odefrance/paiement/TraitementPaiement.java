package fr.univartois.butinfo.odefrance.paiement;

import fr.univartois.butinfo.odefrance.model.paiement.Paiement;

public interface TraitementPaiement {
    void executePaiement(fr.univartois.butinfo.odefrance.model.paiement.Paiement p);
    void remboursement(Paiement p);
}
