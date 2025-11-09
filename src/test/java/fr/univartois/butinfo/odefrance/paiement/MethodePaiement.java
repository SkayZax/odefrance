package fr.univartois.butinfo.odefrance.paiement;

public abstract class MethodePaiement {
    abstract void payer(double montant);
    abstract void rembourser(double montant);
}
