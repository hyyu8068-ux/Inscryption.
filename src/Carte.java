public abstract class Carte {
    private String nom;
    private int pointsDeVie;

    public Carte(String nom, int pointsDeVie) {
        this.nom = nom;
        this.pointsDeVie = pointsDeVie;
    }

    public void recevoirDégâts(int dégâts) {
        pointsDeVie -= dégâts;
        if (pointsDeVie < 0) {
            pointsDeVie = 0;
        }
    }

    public boolean estMorte() {
        return pointsDeVie <= 0;
    }

    public String getNom() {
        return nom;
    }

    public int getPointsDeVie() {
        return pointsDeVie;
    }
}
