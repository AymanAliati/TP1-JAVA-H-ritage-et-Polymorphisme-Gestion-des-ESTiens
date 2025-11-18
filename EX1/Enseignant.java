package EX1;

public class Enseignant extends Staff {

    private String Sectionensg;


    public Enseignant(String nom, int anneearrivee, double salaire, String institut, String sectionensg) {
        super(nom, anneearrivee, salaire, institut);
        this.Sectionensg = sectionensg;
    }

    public String getSectionensg() {
        return Sectionensg;
    }

    public void afficher(){
        super.afficher();
        System.out.println("Section : " + Sectionensg);
        System.out.println("-----------------------------");
    }

    }
