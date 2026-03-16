public class testpoint {
    public static void main(String[] args) {
        Point point1 = new Point();
        point1.initialiser('A', 5);
        System.out.println("le point avant la translation : ");
        point1.affiche();
        point1.translate(5);
         System.out.println("le point apres la translation : ");
        point1.affiche();

    }
}
