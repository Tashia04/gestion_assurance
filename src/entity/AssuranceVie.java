package entity;

public class AssuranceVie extends Assurance {
    private int ageAssure;
    private double capitalGaranti;
    private String beneficaire;

    public AssuranceVie(String nomClient ,double montantCotisation ,int ageAssure ,double capitalGaranti,String beneficaire) {
        super(nomClient,montantCotisation);
        this.ageAssure = ageAssure;
        this.capitalGaranti = capitalGaranti;
        this.beneficaire = beneficaire;
    }

    public int getAgeAssure() {
        return ageAssure;
    }

    public double getCapitalGaranti() {
        return capitalGaranti;
    }

    public String getBeneficaire() {
        return beneficaire;
    }

    @Override
    public double calculerPrime() {
        return getMontantCotisation() *(1+ageAssure/100)*(capitalGaranti/100000);
    }

    @Override
    public String getTypeAssurance() {

        return "entity.Assurance Vie";
    }

    @Override
    public String toString() {
        return "entity.AssuranceVie{" +
                "ageAssure=" + ageAssure +
                ", capitalGaranti=" + capitalGaranti +
                ", beneficaire='" + beneficaire + '\'' +
                ", numeroContrat='" + numeroContrat + '\'' +
                ", nomClient='" + nomClient + '\'' +
                ", montantCotisation=" + montantCotisation +
                '}';
    }
}
