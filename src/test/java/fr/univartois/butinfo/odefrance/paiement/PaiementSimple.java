package fr.univartois.butinfo.odefrance.paiement;

import fr.univartois.butinfo.odefrance.model.paiement.Paiement;
import fr.univartois.butinfo.odefrance.model.paiement.TraitementPaiement;

public class PaiementSimple extends fr.univartois.butinfo.odefrance.model.paiement.Paiement implements TraitementPaiement {
    @Override
    public void executePaiement(fr.univartois.butinfo.odefrance.model.paiement.Paiement p) {

    }

    @Override
    public void remboursement(Paiement p) {

    }
}
