package EX1;

public class Estiens {
    protected String nom;
    protected  int anneearrivee;


    public Estiens (String nom, int anneearrivee) {
        this.nom = nom ;
        this.anneearrivee = anneearrivee;


    }

    public String getNom(){
        return nom;

    }

    public int getAnneearrivee(){
        return anneearrivee;
    }



    public void  afficher(){
        System.out.println("nom : " + nom );
        System.out.println("annee d'arrivee : " +   anneearrivee);


    }


}
