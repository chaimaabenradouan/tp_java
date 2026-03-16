package exercice4;

public class etagere {
    private livre[] livres;
    private int nbLivres;

    public etagere(int nblivres) {
    livres = new livre[nblivres];
    nbLivres = 0;
    }
    // a )
    public int getCapacite() {
    return 
    livres.length;
    }
    // b
    public void ajouter(livre l) {
    if (nbLivres < livres.length) {
        livres[nbLivres] = l;
        nbLivres++;
    } else {
        System.out.println("L'etagere est pleine");
    } 
    } 
    //c
    public livre getLivre(int position) {
    if (position >= 1 && position <= nbLivres) {
        return livres[position - 1];
    }

    return null;
    }
    // d
    public int chercher(String titre, String auteur) {
    for (int i = 0; i < nbLivres; i++) {
        if (livres[i].getTitre().equals(titre) &&
            livres[i].getAuteur().equals(auteur)) {
            return i + 1; 
        }
    }
    return 0; 
    }
    public void supprimer(int position) {
    if (position >= 1 && position <= nbLivres) {
        for (int i = position - 1; i < nbLivres - 1; i++) {
            livres[i] = livres[i + 1]; 
        }
        livres[nbLivres - 1] = null; 
        
        nbLivres--; 
    } else {
        System.out.println("Position invalide");
    }
}


    
}
