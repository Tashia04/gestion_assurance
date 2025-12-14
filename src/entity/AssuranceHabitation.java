package entity;

public class AssuranceHabitation extends Assurance {
   private String adresse;
   private double superficie;
   private boolean zoneRisque;

   //constructeurs
    public AssuranceHabitation(String nomClient ,double montantCotisation, String adresse, double superficie , boolean zoneRisque) {
        super(nomClient,montantCotisation);
        this.adresse = adresse;
        this.superficie = superficie;
        this.zoneRisque = zoneRisque;
    }

    public String getAdresse() {
        return adresse;
    }

    public double getSuperficie() {
        return superficie;
    }

    public boolean isZoneRisque() {
        return zoneRisque;
    }

    @Override
    public double calculerPrime() {
        double coefficientRisque = zoneRisque ? 1.3 : 1.0;
        return montantCotisation *(1 + superficie/1000)* coefficientRisque;
    }

    @Override
    public String getTypeAssurance() {

        return "entity.Assurance Habitation";
    }

    @Override
    public String toString() {
        return "entity.AssuranceHabitation{" +
                "adresse='" + adresse + '\'' +
                ", superficie=" + superficie +
                ", zoneRisque=" + zoneRisque +
                ", numeroContrat='" + numeroContrat + '\'' +
                ", nomClient='" + nomClient + '\'' +
                ", montantCotisation=" + montantCotisation +
                '}';
    }
}
