package EX1;
import java.util.ArrayList;

public class main2 {
    public static void main(String[] args){

        ArrayList<Estiens> P = new ArrayList<Estiens>();
        P.add(new Etudiantreg("mohammed",2013,"s1gid",16.36));
        P.add(new Etudiantreg("chaima",2011,"s2gi",17.5));
        P.add(new Etudiantechange("Bronj",2012,"s1meca",13.5,"kth"));
        P.add(new Enseignant("abdlah",1998,3000,"labssis","S1pQ"));
        P.add(new Secraitaire("najat",2005,5000,"Labissis"));


        for(Estiens e : P){
            e.afficher();
        }

        System.out.println("******************************************************");

        
    }
   
    
}

