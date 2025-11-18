package EX1;

public class Etudiantreg extends Etudiant {

    public Etudiantreg(String nom, int anneearrivee, String nomsection, double moyenne) {
    super(nom, anneearrivee, nomsection, moyenne);
    }

    public void afficher(){
        super.afficher();
        System.out.println("-----------------------------");
    }
}
