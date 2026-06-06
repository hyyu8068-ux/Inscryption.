import java.util.List;
import java.util.ArrayList;

public class Pioche
{
    // liste carte dans la pioche
    private List<CarteAnimal> cartes;

    // on crée la pioche avec une liste de cartes déjà prête
    public Pioche(List<CarteAnimal> cartes)
    {
        this.cartes = new ArrayList<>(cartes);
    }

    // retire et retourne la première carte de la pioche
    public CarteAnimal piocher()
    {
        return cartes.remove(0);
    }

    // ajout de la carte en fin pioche
    public void ajouterCarte(CarteAnimal carte)
    {
        cartes.add(carte);
    }

    // retourne le reste de carte qui reste
    public int getNbCartes()
    {
        return cartes.size();
    }

    // retourne true si pioche vide
    public boolean estVide()
    {
        return cartes.isEmpty();
    }
}
