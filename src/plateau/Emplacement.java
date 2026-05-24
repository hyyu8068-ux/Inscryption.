public class Emplacement {
    private Carte carte;

    public Emplacement() {
        this.carte = null;
    }

    public Carte getCarte() { return carte; }
    public void setCarte(Carte carte) { this.carte = carte; }
    public boolean estLibre() { return carte == null; }
    public void retirerCarte() { this.carte = null; }
}
