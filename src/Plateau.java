public class Plateau {
    private static final int NB_EMPLACEMENTS = 4;

    private Emplacement[] ligneJoueur;
    private Emplacement[] ligneAdversaire;
    private Emplacement[] ligneProchain;

    public Plateau() {
        ligneJoueur     = new Emplacement[NB_EMPLACEMENTS];
        ligneAdversaire = new Emplacement[NB_EMPLACEMENTS];
        ligneProchain   = new Emplacement[NB_EMPLACEMENTS];
        for (int i = 0; i < NB_EMPLACEMENTS; i++) {
            ligneJoueur[i]     = new Emplacement();
            ligneAdversaire[i] = new Emplacement();
            ligneProchain[i]   = new Emplacement();
        }
    }

    public Emplacement getEmplacementJoueur(int index)     { return ligneJoueur[index]; }
    public Emplacement getEmplacementAdversaire(int index) { return ligneAdversaire[index]; }
    public Emplacement getEmplacementProchain(int index)   { return ligneProchain[index]; }
    public int getNbEmplacements()                         { return NB_EMPLACEMENTS; }
}
