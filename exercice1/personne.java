public class personne{
    String cin;
    String nom;
    String prenom;
    String email;
    int age;
    
    public void initialiser(String cin, String nom, String prenom, String email, int age){
        this.cin = cin ;
        this.nom = nom;
        this.prenom = prenom ;
        this.email = email;
        this.age = age ;

    }

    public void AfficherPersonne(){
        System.out.println("Voici les information de la personne ");
        System.out.println("Cin :" + cin);
        System.out.println("Nom :" + nom);
        System.out.println("Prenom :" + prenom);
        System.out.println("Email :" + email);
        System.out.println("Age :" + age);


    }
}