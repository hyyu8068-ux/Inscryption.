import java.util.ArrayList;
import java.util.List;

/**
 * Fichier de test VISUEL pour l'affichage.
 * Lance ce fichier et vérifie avec tes yeux que l'affichage est correct.
 * Chaque test affiche ce qu'il teste, puis le résultat attendu en commentaire.
 */
public class TestAffichage {

    public static void main(String[] args) {
        testPlateauVide();
        testPlateauAvecCartes();
        testMainJoueur();
        testActions();
        testMessages();
    }

    // ------------------------------------------------------------------ //

    static void testPlateauVide() {
        afficherTitreDuTest("TEST 1 : Plateau entièrement vide, score = 0");

        Plateau plateau = new Plateau();
        Affichage.afficherPlateau(plateau, 0);

        afficherAttendu(
            "- 3 lignes de 4 emplacements vides (étoiles)",
            "- Les étiquettes A1 A2 A3 A4 (adversaire/prochain)",
            "- Les étiquettes B1 B2 B3 B4 (joueur)",
            "- 'Score' et '0' à gauche de la ligne joueur",
            "- Des flèches || et \\/ entre les lignes"
        );
    }

    // ------------------------------------------------------------------ //

    static void testPlateauAvecCartes() {
        afficherTitreDuTest("TEST 2 : Plateau avec des cartes");

        Plateau plateau = new Plateau();

        // Prochain tour adversaire
        plateau.getEmplacementProchain(0).setCarte(
            new CarteAnimal("Louveteau", 1, 1, 1, 0, false));
        plateau.getEmplacementProchain(2).setCarte(
            new CarteAnimal("Moineau", 1, 2, 1, 0, true));

        // Adversaire
        plateau.getEmplacementAdversaire(3).setCarte(
            new CarteAnimal("Corbeau", 2, 3, 2, 0, true));

        // Joueur
        plateau.getEmplacementJoueur(1).setCarte(
            new CarteObstacle("Rocher", 5));
        plateau.getEmplacementJoueur(2).setCarte(
            new CarteAnimal("Hermine", 1, 3, 1, 0, false));

        Affichage.afficherPlateau(plateau, 2);

        afficherAttendu(
            "- Louveteau en A1 (prochain tour)",
            "- Moineau en A3 avec 'Volant' (prochain tour)",
            "- Corbeau en A4 avec 'Volant' (adversaire)",
            "- Rocher en B2 avec PV: 5 (joueur)",
            "- Hermine en B3 avec PV: 3 Att: 1 (joueur)",
            "- Score = 2 à gauche"
        );
    }

    // ------------------------------------------------------------------ //

    static void testMainJoueur() {
        afficherTitreDuTest("TEST 3 : Main du joueur avec 4 cartes, 11 cartes en pioche");

        List<CarteAnimal> main = new ArrayList<>();
        main.add(new CarteAnimal("Ecureuil", 0, 1, 0, 0, false));
        main.add(new CarteAnimal("Ecureuil", 0, 1, 0, 0, false));
        main.add(new CarteAnimal("Hermine",  1, 3, 1, 0, false));
        main.add(new CarteAnimal("Ecureuil", 0, 1, 0, 0, false));

        Affichage.afficherMainEtPioche(main, 11);

        afficherAttendu(
            "- 4 cartes numérotées 1. 2. 3. 4.",
            "- Chaque carte avec son nom, PV, Att, Sang, Os",
            "- La pioche à droite avec '11' et 'cartes'"
        );

        afficherTitreDuTest("TEST 3b : Main vide");
        Affichage.afficherMainEtPioche(new ArrayList<>(), 15);
        afficherAttendu("- Message 'aucune carte en main'");

        afficherTitreDuTest("TEST 3c : Main avec 1 seule carte");
        List<CarteAnimal> mainCourte = new ArrayList<>();
        mainCourte.add(new CarteAnimal("Loup", 3, 2, 2, 0, false));
        Affichage.afficherMainEtPioche(mainCourte, 8);
        afficherAttendu(
            "- 1 carte numérotée 1.",
            "- Pioche à droite avec '8'"
        );
    }

    // ------------------------------------------------------------------ //

    static void testActions() {
        afficherTitreDuTest("TEST 4a : Actions SANS avoir pioché (piocher doit apparaître)");
        Affichage.afficherActions(false);
        afficherAttendu(
            "- [fin]",
            "- [piocher]",
            "- [placer <num carte> <position>]",
            "- Le $ à la fin"
        );

        System.out.println();
        afficherTitreDuTest("TEST 4b : Actions APRÈS avoir pioché (piocher ne doit PAS apparaître)");
        Affichage.afficherActions(true);
        afficherAttendu(
            "- [fin]",
            "- [placer <num carte> <position>]",
            "- PAS de [piocher]",
            "- Le $ à la fin"
        );
    }

    // ------------------------------------------------------------------ //

    static void testMessages() {
        afficherTitreDuTest("TEST 5 : Messages divers");

        System.out.println("-- Erreur --");
        Affichage.afficherErreur("Position invalide, utilisez B1 à B4");

        System.out.println("-- Résumé tour avec attaques --");
        List<String> attaques = new ArrayList<>();
        attaques.add("Hermine (B3) attaque case vide -> +1 point pour vous");
        attaques.add("Corbeau (A4) vole directement -> +2 points pour l'adversaire");
        Affichage.afficherResumeTour(attaques);

        System.out.println("-- Résumé tour sans attaque --");
        Affichage.afficherResumeTour(new ArrayList<>());

        System.out.println("-- Victoire joueur --");
        Affichage.afficherVictoire(true);

        System.out.println("-- Victoire adversaire --");
        Affichage.afficherVictoire(false);

        System.out.println("-- Titre partie --");
        Affichage.afficherTitre("Inscryption", 1);

        afficherAttendu(
            "- Message d'erreur visible",
            "- Les deux attaques listées",
            "- 'Aucune attaque' quand liste vide",
            "- Message gagné/perdu selon le cas",
            "- Titre avec numéro de partie"
        );
    }

    // ------------------------------------------------------------------ //
    //  Utilitaires d'affichage du test                                    //
    // ------------------------------------------------------------------ //

    static void afficherTitreDuTest(String titre) {
        System.out.println();
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("  " + titre);
        System.out.println("╚══════════════════════════════════════════════╝");
    }

    static void afficherAttendu(String... lignes) {
        System.out.println();
        System.out.println("  ✔ Ce que tu dois voir :");
        for (String l : lignes) {
            System.out.println("    - " + l);
        }
        System.out.println();
    }
}
