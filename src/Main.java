import cartes.CarteAnimal;
import cartes.CarteFactory;
import plateau.Plateau;

public class Main {
    public static void main(String[] args) {
        Plateau monPlateau = new Plateau();

// On crée un Loup grâce à ton usine
        CarteAnimal monLoup = CarteFactory.creerLoup();

// ON TESTE TA MÉTHODE : On pose le loup sur la toute première case de ta ligne (la case numéro 0)
        monPlateau.getEmplacementJoueur(0).setCarte(monLoup);

// On vérifie si la case n'est plus libre et contient bien le loup
        System.out.println("La case 0 est-elle libre ? " + monPlateau.getEmplacementJoueur(0).estLibre());
        System.out.println("Nom de la carte sur la case 0 : " + monPlateau.getEmplacementJoueur(0).getCarte().getNom());
    }
}
