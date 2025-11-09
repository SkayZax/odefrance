package fr.univartois.butinfo.odefrance.client;

import fr.univartois.butinfo.odefrance.model.client.Commune;

import java.util.Objects;

public class Adresse {
    private int numero;
    private String voie;
    private fr.univartois.butinfo.odefrance.model.client.Commune commune;

    public Adresse(int numero, String voie, fr.univartois.butinfo.odefrance.model.client.Commune commune) {
        this.numero = numero;
        this.voie = voie;
        this.commune = commune;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getVoie() {
        return voie;
    }

    public void setVoie(String voie) {
        this.voie = voie;
    }

    public fr.univartois.butinfo.odefrance.model.client.Commune getCommune() {
        return commune;
    }

    public void setCommune(Commune commune) {
        this.commune = commune;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof fr.univartois.butinfo.odefrance.model.client.Adresse adresse)) return false;
        return getNumero() == adresse.getNumero() && Objects.equals(getVoie(), adresse.getVoie()) && Objects.equals(getCommune(), adresse.getCommune());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getNumero(), getVoie(), getCommune());
    }

    @Override
    public String toString() {
        return "Adresse{" +
                "numero=" + numero +
                ", voie='" + voie + '\'' +
                ", commune=" + commune +
                '}';
    }
}
