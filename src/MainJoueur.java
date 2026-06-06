import java.util.List;
import java.util.ArrayList;

public class MainJoueur
{
    // liste des cartes main jouer
    private List<CarteAnimal> cartes;

    // crée main vide
    public MainJoueur()
    {
        this.cartes = new ArrayList<>();
    }

    // ajoute carte dans main
    public void ajouterCarte(CarteAnimal carte)
    {
        cartes.add(carte);
    }

    // retire et retourne une carte selon son index (commence à 0)
    public CarteAnimal retirerCarte(int index)
    {
        return cartes.remove(index);
    }

    // retourne une carte sans la retirer
    public CarteAnimal getCarte(int index)
    {
        return cartes.get(index);
    }

    // retourne nb carte en main
    public int getNbCartes()
    {
        return cartes.size();
    }

    // retourne toute liste cartes
    public List<CarteAnimal> getCartes()
    {
        return cartes;
    }
}
