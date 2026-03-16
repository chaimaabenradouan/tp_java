package exercice4;

public class livre {
    String Titre ;
    String auteur ;
    double prix ;
    int nbpages ;
    boolean prixfixe ;

    public livre(String Titre, String auteur, int nbpages){
        this.Titre = Titre;
        this.auteur = auteur;
        this.nbpages = nbpages;
        this.prix = -1;
        this.prixfixe = false ;

    }
    public livre(String Titre, String auteur, int nbpages, double prix){
        this.Titre = Titre;
        this.auteur = auteur;
        this.nbpages = nbpages;
        this.prix = prix;
        this.prixfixe = true ;

    }
    public String getTitre(){
        return Titre;
    }

    public String getAuteur(){
        return auteur;
    }

    public double getPrix(){
        return prix;
    }

    public int getNbpages(){
        return nbpages;
    }
    public void setprix(double prix){
        if(!prixfixe){
            this.prix = prix;
            prixfixe = true ;
        }
        else{
            System.out.println("Erreur : le prix est déjà fixé.");
        }
    }
    
    public boolean prixFixe() {
        return prixfixe;
    }
    
    public String toString(){
        if(prix == -1){
            return "Titre : " + Titre + ", Auteur : " + auteur +
               ", Pages : " + nbpages +
               ", Prix pas encore donné";
        }
        else {
            return "Titre : " + Titre + ", Auteur : " + auteur +
               ", Pages : " + nbpages +
               ", Prix " + prix;
        }
    }

    public int compare(livre l) {
    if (this.nbpages == l.nbpages)
        return 0;
    else if (this.nbpages > l.nbpages)
        return 1;
    else
        return -1;
    }

    

    

}




