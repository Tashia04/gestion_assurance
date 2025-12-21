package entity;

public  class Assurance {
    protected int id;
    protected String numeroContrat;
    protected String nomClient;
    protected double montantCotisation;
    private static int compteurContrats =0;

//    constructeurs
    public Assurance( String nomClient, double montantCotisation) {
        compteurContrats++;
        this.numeroContrat = String.format("ASS%04d", compteurContrats);
        this.nomClient = nomClient;
        this.montantCotisation = montantCotisation;

    }

    public Assurance(int id, String numeroContrat, String nomClient, double montantCotisation) {
        this.id = id;
        this.numeroContrat = numeroContrat;
        this.nomClient = nomClient;
        this.montantCotisation = montantCotisation;
    }

    //methodes abstrait
    public  double  calculerPrime(){
        return  0;
    };
    public  String getTypeAssurance(){
        return "Assurance";
    };

    //methodes concretes
    public double calculCoutTolal(int nbAnnee){
        return calculerPrime()*nbAnnee;
    }

    public String getNumeroContrat() {
        return numeroContrat;
    }

    public String getNomClient() {
        return nomClient;
    }

    public double getMontantCotisation() {
        return montantCotisation;
    }

    public static int getCompteurContrats() {
        return compteurContrats;
    }

    public int getId() {
        return id;
    }

    //methode de static
    public static int getNombreContrats() {
        return compteurContrats;
    }
    //methode de surchage de coutTotal
    public double calculerCoutTotal(int nbAnnees, double tauxReduction){
        double coutSansReduction = calculCoutTolal(nbAnnees);
        double reduction = coutSansReduction *(tauxReduction/100.0);
        return coutSansReduction - reduction;
    }

    //methode static avance
    public static double calculerPrimeMoyenne(Assurance[] assurances){
        if(assurances== null || assurances.length==0){
            return 0;
        }
        double total = 0;
        for (Assurance a : assurances) {
            total += a.calculerPrime();
        }
        return total/assurances.length;

    }

    //affichage avec la methode toString

    @Override
    public String toString() {
        return "entity.Assurance{" +
                "numeroContrat='" + numeroContrat + '\'' +
                ", nomClient='" + nomClient + '\'' +
                ", montantCotisation=" + montantCotisation +
                '}';
    }


}
