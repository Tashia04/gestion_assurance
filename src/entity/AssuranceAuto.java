package entity;

public class AssuranceAuto extends Assurance {
    private String immatriculation;
    private int puissanceFiscale;
    private int bonusMalus;

    //constructeurs
   public AssuranceAuto(String nomClient ,double montantCotisation ,String immatriculation , int puissanceFiscale , int bonusMalus ) {
       super(nomClient,montantCotisation);
       this.immatriculation = immatriculation;
       this.puissanceFiscale = puissanceFiscale;
       this.bonusMalus = bonusMalus;

   }




    @Override
    public double calculerPrime() {
        return montantCotisation *(1+puissanceFiscale*0.05)*(bonusMalus/100.0);
    }

    @Override
    public String getTypeAssurance() {

       return "entity.Assurance Auto";
    }
    //afficher le tostring


    @Override
    public String toString() {
        return "entity.AssuranceAuto{" +
                "immatriculation='" + immatriculation + '\'' +
                ", puissanceFiscale=" + puissanceFiscale +
                ", bonusMalus=" + bonusMalus +
                ", numeroContrat='" + numeroContrat + '\'' +
                ", nomClient='" + nomClient + '\'' +
                ", montantCotisation=" + montantCotisation +
                '}';
    }
}//methode de static
