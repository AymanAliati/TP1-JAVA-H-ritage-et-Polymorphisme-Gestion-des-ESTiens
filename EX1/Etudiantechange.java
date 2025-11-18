package EX1;

public class Etudiantechange extends Etudiant {
    private String uniorigine;


    public Etudiantechange(String nom, int anneearrivee, String nomsection, double moyenne, String uniorigine) {
        super(nom, anneearrivee, nomsection, moyenne);
        this.uniorigine = uniorigine;
    }

    public String getUniorigine(){
        return uniorigine;
    }


    public void afficher(){
        super.afficher();
        System.out.println("uniorigine : " + uniorigine);
        System.out.println("-----------------------------");
    }


    }



