import plateau.Balance;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestBalance {

    @Test
    public void testEvolutionScoreEtVictoire() {
        Balance maBalance = new Balance();

        // 1. Au début, le score est de 0 et la partie est en cours
        assertEquals(0, maBalance.getScore());
        assertFalse(maBalance.verifierVictoire());

        // 2. Le joueur fait 3 points de dégâts
        maBalance.ajouterPointsJoueur(3);
        assertEquals(3, maBalance.getScore());
        assertFalse(maBalance.verifierVictoire()); // Pas encore de victoire (il faut 5)

        // 3. L'adversaire réplique avec 4 points de dégâts (le score passe à -1)
        maBalance.ajouterPointsAdversaire(4);
        assertEquals(-1, maBalance.getScore());

        // 4. L'adversaire attaque encore avec 4 points (le score passe à -5)
        maBalance.ajouterPointsAdversaire(4);
        assertEquals(-5, maBalance.getScore());

        // 5. On vérifie que le jeu détecte bien la victoire de l'adversaire
        assertTrue(maBalance.verifierVictoire());
        assertEquals("Adversaire", maBalance.getVainqueur());
    }
}