import entity.Assurance;

public class GestionnaireAssurance {
    //version 1

    public void afficherInfo(Assurance a){
        System.out.println(a.toString());
        System.out.println("Prime annuaire :" +a.calculerPrime());
        System.out.println("-----------------------------------------------------------");
    }

    //version 2 tableau complet

    public void afficherInfo(Assurance[] assurances){
        for(Assurance a : assurances){
//            System.out.println(a.calculerPrime());
            afficherInfo(a);
        }
    }

    //version 3 afficher par type
    public void afficherInfo(Assurance[] assurances, String typeFiltre){
        for(Assurance a : assurances){
            if(a.getTypeAssurance().equalsIgnoreCase(typeFiltre)){
                afficherInfo(a);
            }
        }
    }

    //calcule chiffre affaire
    public double calculerChifreAffaire(Assurance[] assurances){
        double calculerChifreAffaire = 0;
        for(Assurance a : assurances){
            calculerChifreAffaire += a.calculerPrime();
        }
        return calculerChifreAffaire;
    }

    //nouvelle methode de comperaison
    public Assurance trouverMoinsChere(Assurance[] assurances) {
        if (assurances == null || assurances.length == 0) {
            return null;
        }
        Assurance moinsChere = assurances[0];
        for (Assurance a : assurances) {
            if (a.calculerPrime() < moinsChere.calculerPrime()) {
                moinsChere = a;
            }
        }
        return moinsChere;
    }


}
