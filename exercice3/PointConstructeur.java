package exercice3;
public class PointConstructeur{
    char nom;
    double abscisse;

    public PointConstructeur(char nom, double abscisse){
        this.nom = nom;
        this.abscisse = abscisse;
    }

    public void affiche(){
        System.out.println("nom : " + nom + " et abscisse :" + abscisse);
    }
    public void translate(double x){
        abscisse = abscisse + x ;
    }


}