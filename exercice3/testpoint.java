package exercice3;

public class testpoint {
    public static void main(String[] args) {
        PointConstructeur point2 = new PointConstructeur('B', 6);
        System.out.println("le point avant la translation : ");
        point2.affiche();
        point2.translate(7);
        System.out.println("le point apres la translation : ");
        point2.affiche();

    }
    
}
