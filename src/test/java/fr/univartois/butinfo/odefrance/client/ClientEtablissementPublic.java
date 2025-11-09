package fr.univartois.butinfo.odefrance.client;

import fr.univartois.butinfo.odefrance.model.client.Client;
import fr.univartois.butinfo.odefrance.model.client.TypeClient;
import fr.univartois.butinfo.odefrance.model.client.TypeEtablissement;

import static fr.univartois.butinfo.odefrance.model.client.TypeClient.ETABLISSEMENT_PUBLIC;

public class ClientEtablissementPublic extends Client {
    private String nom;
    private TypeEtablissement type;

    private final TypeClient typeClient = ETABLISSEMENT_PUBLIC;

    @Override
    public void ajoutPointsFidelite(double achat) {
        int nbTranches = Double.valueOf(achat).intValue() / 500;
        pointsFidelite += nbTranches * 10;
    }

    @Override
    public String getTypeClient() {
        return typeClient.toString();
    }

    @Override
    public String toString() {
        return "ClientEtablissementPublic{" +
                "type=" + type +
                ", code=" + code +
                ", dateInscription=" + dateInscription +
                ", adresse=" + adresse +
                ", telephone='" + telephone + '\'' +
                ", email='" + email + '\'' +
                ", pointsFidelite=" + pointsFidelite +
                '}';
    }
}
