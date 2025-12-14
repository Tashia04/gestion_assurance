import entity.Assurance;
import entity.AssuranceAuto;
import entity.AssuranceHabitation;
import entity.AssuranceVie;
import enumeration.AssuranceEnum;

public class TestAssurance {
    public static void main(String[] args) {
        Assurance a1 =new AssuranceAuto("Fatou Ndiaye" ,4000,"DK-4590-AA",7,90);
        Assurance a2 =new AssuranceHabitation("Omar Sam",5000,"Dakar ",150,false);
        Assurance a3 =new AssuranceVie("Baba Gueye ",6000,22,3500,"Fatim Gueye");
        Assurance a4 =new AssuranceAuto("Mamadou Diop",3000,"TH-3930-BB",5,50);
        Assurance a5 =new AssuranceHabitation("Moussa diouf",9000,"Pikine ",150,true);

        // creation du tableau
        Assurance[] assurances = {a1,a2,a3,a4,a5};

        //gestionnaire
        GestionnaireAssurance gestionnaireAssurance = new GestionnaireAssurance();
        System.out.println("-----------Affichage Individuels--------------------");
        gestionnaireAssurance.afficherInfo(a1);
        gestionnaireAssurance.afficherInfo(a2);

        System.out.println("-----------------Affichage Globales------------------------------");
        gestionnaireAssurance.afficherInfo(assurances);


        System.out.println("----------------Affichages Filtre par entity.Assurance Auto-----------------------------------------");
        gestionnaireAssurance.afficherInfo(assurances, AssuranceEnum.Auto.label);//la on doit utiliser les enumeration

        System.out.println("----------------Affichages Filtre par entity.Assurance Vie-----------------------------------------");
        gestionnaireAssurance.afficherInfo(assurances,"entity.Assurance Vie");

        System.out.println("-----------------Demonstration du polymorphisme -----------------------");
        for(Assurance a : assurances){
            System.out.println(a.getTypeAssurance()+
                    "Client: "+a.getNomClient()+
                    "Prime"+a.calculerPrime());

        }

        System.out.println("----------------------Nombre Total de Contrat---------------------------------------");
        System.out.println("Total :"+Assurance.getNombreContrats());

        System.out.println("------------------------Chiffres Affaires-------------------------------------------");
        double chiffreAffaire =gestionnaireAssurance.calculerChifreAffaire(assurances);
        System.out.println("Chiffre Affaire Total :"+chiffreAffaire);





    }
}
