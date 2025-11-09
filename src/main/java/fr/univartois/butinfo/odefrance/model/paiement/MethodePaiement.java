package fr.univartois.butinfo.odefrance.model.paiement;

public abstract class MethodePaiement {
    abstract void payer(double montant);
    abstract void rembourser(double montant);
}
