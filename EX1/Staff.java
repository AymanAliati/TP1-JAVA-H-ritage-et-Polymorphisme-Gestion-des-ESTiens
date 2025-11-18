package EX1;

public class Staff extends Estiens{
    protected double salaire;
    protected String institut;


    public Staff (String nom, int anneearrivee, double salaire, String institut) {
        super(nom, anneearrivee);
        this.salaire = salaire;
        this.institut = institut;
    }

    public double getSalaire(){
        return salaire;
    }

    public String getInstitut(){
        return institut;
    }

    public void afficher(){
        super.afficher();
        System.out.println("institut : " + institut);
        System.out.println("salaire : " + salaire);
       
    }




    }

