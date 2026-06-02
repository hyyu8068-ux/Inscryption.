package joueur;

import cartes.Carte;
import java.util.ArrayList;
import java.util.List;

public class Pioche {
    private List<Carte> cartes;

    public Pioche(){

        this.cartes = new ArrayList<>();
    }

    public void ajouterCarte(Carte carte ){
        this.cartes.add(carte);
    }

    public Carte piocher(){

            if(this.cartes.isEmpty()){
                return null;
            }
            return  this.cartes.removeFirst();

    }

    public int getTaille(){
        return this.cartes.size();
    }
}
