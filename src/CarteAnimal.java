public class CarteAnimal extends Carte {
    private int attaque;
    private int gouttesDeSang;
    private int os;
    private boolean volant;

    public CarteAnimal(String nom, int pointsDeVie, int attaque, int gouttesDeSang, int os, boolean volant)
    {
        super(nom, pointsDeVie);
        this.attaque = attaque;
        this.gouttesDeSang = gouttesDeSang;
        this.os = os;
        this.volant = volant;
    }

    public int attaquer(Carte cible)
    {
        cible.recevoirDégâts(attaque);
        return attaque;
    }

    public int getAttaque()
    {
        return attaque;
    }

    public boolean isVolant()
    {
        return volant;
    }

    public int getCoutSang()
    {
        return gouttesDeSang;
    }

    public int getCoutOs()
    {
        return os;
    }
}
