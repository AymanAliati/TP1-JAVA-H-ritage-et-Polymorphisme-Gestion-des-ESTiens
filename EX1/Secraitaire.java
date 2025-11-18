package EX1;

public class Secraitaire extends Staff {

    public Secraitaire(String nom, int anneearrivee, double salaire, String institut) {
        super(nom, anneearrivee, salaire, institut);

    }

    public void afficher(){
        super.afficher();
        System.out.println("-----------------------------");
    }
    }

