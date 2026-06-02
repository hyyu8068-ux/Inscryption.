package joueur;

import cartes.Carte;

public class Joueur {
    // les ressources du joueur

    private int nbOsDisponibles;
    private boolean aPioche; // si il a deja piocher
    private  Pioche pioche;
    private MainJoueur main;

    // le constructeur
    public Joueur(){
        this.nbOsDisponibles = 0;
        this.aPioche = false;

        this.pioche = new Pioche();
        this.main = new MainJoueur();
    }

    public void piocher(){
        Carte cartePiochee  = this.pioche.piocher();

        // si  pioche n est pas vide
        if (cartePiochee != null) {
            this.main.ajouterCarte(cartePiochee);
            this.aPioche = true; // On mémorise qu'il a pioché
        }
    }

    //  Les "Getters" pour lire les informations

        public int getNbOs() {
        return this.nbOsDisponibles;
     }

        public Pioche getPioche() {
        return this.pioche;
        }

        public MainJoueur getMain() {
        return this.main;
        }
}






