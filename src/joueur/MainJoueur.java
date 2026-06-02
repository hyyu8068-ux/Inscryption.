package joueur;

import cartes.Carte;
import java.util.ArrayList;
import java.util.List;

public class MainJoueur {
    private List<Carte> cartesEnMain;

    public MainJoueur() {
        this.cartesEnMain = new ArrayList<>();

    }

    // Quand le joueur pioche une carte , on ajoute ici
    public void ajouterCarte(Carte carte) {
        if (carte != null) {
            this.cartesEnMain.add(carte);
        }
    }


    // Quand le joueur jouer , on enleve une carte en main
    public Carte jouerCarte(int index) {
        if (index >= 0 && index < this.cartesEnMain.size()) {
            return this.cartesEnMain.remove(index);
        }
        return null;
        }// si il s est trompe

        // pour voir tout les cartes en main
        public List<Carte> getCartes () {
            return this.cartesEnMain;
        }
    }
