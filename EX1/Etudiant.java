package EX1;

public class Etudiant extends Estiens{
    protected String nomsection;
    protected double moyenne;


    public Etudiant(String nom , int anneearrivee , String nomsection , double moyenne ){
        super(nom , anneearrivee);
        this.nomsection = nomsection;
        this.moyenne = moyenne;
    }

    public String getNomsection() {
        return nomsection;

    }
    public double getMoyenne() {
        return moyenne;
    }

    public void afficher(){
        super.afficher();
        System.out.println("nomsection : " + nomsection);
        System.out.println("moyenne : " + moyenne);
        
    }
}
