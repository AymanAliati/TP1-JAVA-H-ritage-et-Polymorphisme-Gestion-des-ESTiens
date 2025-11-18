package EX1;

public class main {
    public static void main(String[] args) {

        Estiens[] T = new Estiens[5];

        T [0] = new Etudiantreg("mohammed",2013,"s1gid",16.36);
        T[1] = new Etudiantreg("chaima",2011,"s2gi",17.5);
        T [2] = new Etudiantechange("Bronj",2012,"s1meca",13.5,"kth");
        T[3] = new Enseignant("abdlah",1998,3000,"labssis","S1pQ");
        T [4] = new Secraitaire("najat",2005,5000,"Labissis");


    



       for(Estiens e : T ){
           e.afficher();
       }

    }

}
