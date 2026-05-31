import java.util.ArrayList;
import java.util.List;

public class Adversaire
{
    private Pioche pioche;
    private List<CarteAnimal> main;

    public Adversaire(Pioche pioche)
    {
        this.pioche = pioche;
        this.main = new ArrayList<>();
    }

    public void initialiserMain()
    {
        for (int i = 0; i < 4; i++)
        {
            if (!pioche.estVide())
                main.add(pioche.piocher());
        }
    }

    public void piocher()
    {
        if (!pioche.estVide())
            main.add(pioche.piocher());
    }

    public void annoncerProchainTour(Plateau plateau)
    {
        for (int i = 0; i < plateau.getNbEmplacements(); i++)
            plateau.getEmplacementProchain(i).retirerCarte();

        int colonne = 0;
        for (int i = 0; i < main.size() && colonne < plateau.getNbEmplacements(); i++)
        {
            while (colonne < plateau.getNbEmplacements()
                    && !plateau.getEmplacementAdversaire(colonne).estLibre())
                colonne++;

            if (colonne < plateau.getNbEmplacements())
            {
                plateau.getEmplacementProchain(colonne).setCarte(main.get(i));
                colonne++;
            }
        }
    }

    public void jouerTour(Plateau plateau)
    {
        for (int col = 0; col < plateau.getNbEmplacements() && !main.isEmpty(); col++)
        {
            if (plateau.getEmplacementAdversaire(col).estLibre())
                plateau.getEmplacementAdversaire(col).setCarte(main.remove(0));
        }

        for (int i = 0; i < plateau.getNbEmplacements(); i++)
            plateau.getEmplacementProchain(i).retirerCarte();
    }

    public List<CarteAnimal> getMain()
    {
        return main;
    }

    public Pioche getPioche()
    {
        return pioche;
    }
}
