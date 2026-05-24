public class CarteObstacle extends Carte {

    public CarteObstacle(String nom, int pointsDeVie) {
        super(nom, pointsDeVie);
    }

    public void afficher() {
        System.out.println(getNom() + " (PV: " + getPointsDeVie() + ")");
    }
}
