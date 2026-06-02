package plateau;

import cartes.Carte;




public class Emplacement {
    private Carte carte;


    //le constructeur
    public Emplacement(){
        this.carte=null;
    }

    //verifier si la case est libre
    public boolean estLibre(){
        return this.carte == null;
    }

    //Recupere la carte
    public Carte getCarte(){
        return this.carte;
    }

    //poser une carte sur l emplacement
    public void setCarte(Carte nouvelleCarte){
        this.carte = nouvelleCarte;
    }

    //enlever la carte de l emplacement
    public void retireCarte(){
        this.carte = null;

    }


}

