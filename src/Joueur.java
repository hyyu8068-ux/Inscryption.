import java.util.List;
import java.util.ArrayList;

public class Joueur
{
    private Pioche pioche;
    private List<CarteAnimal> main;
    private int os;
    private boolean aPioche;

    public Joueur(Pioche pioche)
    {
        this.pioche = pioche;
        this.main = new ArrayList<>();
        this.os = 0;
        this.aPioche = false;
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
        if (!aPioche && !pioche.estVide())
        {
            main.add(pioche.piocher());
            aPioche = true;
        }
    }

    public boolean peutPoser(CarteAnimal carte, int nbCartesJoueurSurPlateau)
    {
        if (carte.getCoutSang() > 0)
            return nbCartesJoueurSurPlateau >= carte.getCoutSang();
        return os >= carte.getCoutOs();
    }