package entity;

public class AssuranceSante extends Assurance {
    private String typeFormule;
    private int nbBeneficiaire;

    public AssuranceSante(String nomClient ,double montantCotisation, String  typeFormule, int nbBeneficiaire) {
        super(nomClient,montantCotisation);
        this.typeFormule = typeFormule;
        this.nbBeneficiaire = nbBeneficiaire;


    }

    @Override
    public double calculerPrime() {
        double coefFormule = 1.0;
        switch (typeFormule.toLowerCase()) {
            case "basique":
                coefFormule = 1.0;
                break;
            case "confort":
                coefFormule = 1.3;
                break;
            case "premiun":
                coefFormule = 1.6;
                break;

        }

        return getMontantCotisation() * coefFormule * nbBeneficiaire;
    }

    @Override
    public String getTypeAssurance() {
        return "entity.Assurance Sante";
    }

    public String getTypeFormule() {
        return typeFormule;
    }

    public int getNbBeneficiaire() {
        return nbBeneficiaire;
    }

    @Override
    public String toString() {
        return "entity.AssuranceSante{" +
                "typeFormule='" + typeFormule + '\'' +
                ", nbBeneficiaire=" + nbBeneficiaire +
                ", numeroContrat='" + numeroContrat + '\'' +
                ", nomClient='" + nomClient + '\'' +
                ", montantCotisation=" + montantCotisation +
                '}';
    }
}
