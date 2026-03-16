public class Point{
    char nom;
    double abscisse;

    public void initialiser(char nom, double abscisse){
        this.nom = nom ;
        this.abscisse = abscisse;

    }
    
    public void initialiser1(Point p){
        this.nom = p.nom;
        this.abscisse = p.abscisse;
    }

    public void affiche(){
        System.out.println("Le nom est : " + nom + " abscisse " + abscisse);
    }
    public void translate(double x){
        abscisse = abscisse + x ;

    }
}