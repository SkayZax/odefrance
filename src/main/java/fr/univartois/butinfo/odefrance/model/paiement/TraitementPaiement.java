package fr.univartois.butinfo.odefrance.model.paiement;

public interface TraitementPaiement {
    void executePaiement(Paiement p);
    void remboursement(Paiement p);
}
