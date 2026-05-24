import java.util.List;

public class Affichage {

    private static final int LARGEUR_CARTE  = 13;
    private static final int HAUTEUR_BLOC   = 7;
    private static final String SEP         = "   ";
    private static final int LARGEUR_SCORE  = 9;


    //  AFFICHAGE COMPLET D'UN TOUR


    /**
     * Affiche l'état complet du jeu : plateau, main, pioche, actions.
     */
    public static void afficherTour(Plateau plateau, int score,
                                    List<CarteAnimal> main, int nbCartespioche,
                                    boolean aPioche) {
        System.out.println();
        afficherPlateau(plateau, score);
        System.out.println();
        afficherMainEtPioche(main, nbCartespioche);
        System.out.println();
        afficherActions(aPioche);
    }


    //  PLATEAU                                                            //


    public static void afficherPlateau(Plateau plateau, int score) {
        int n = plateau.getNbEmplacements();

        afficherLigneAvecIndent(buildBlocs(plateau, "prochain", n), false, 0);
        afficherSeparateurs(n);
        afficherLigneAvecIndent(buildBlocs(plateau, "adversaire", n), false, 0);
        afficherSeparateurs(n);
        afficherLigneAvecScore(buildBlocs(plateau, "joueur", n), score);
    }

    private static void afficherLigneAvecIndent(String[][] blocs, boolean avecScore, int score) {
        for (int row = 0; row < HAUTEUR_BLOC; row++) {
            System.out.print(" ".repeat(LARGEUR_SCORE));
            for (int col = 0; col < blocs.length; col++) {
                if (col > 0) System.out.print(SEP);
                System.out.print(blocs[col][row]);
            }
            System.out.println();
        }
    }

    private static void afficherLigneAvecScore(String[][] blocs, int score) {
        String[] colonneScore = buildColonneScore(score, HAUTEUR_BLOC);
        for (int row = 0; row < HAUTEUR_BLOC; row++) {
            System.out.print(colonneScore[row]);
            for (int col = 0; col < blocs.length; col++) {
                if (col > 0) System.out.print(SEP);
                System.out.print(blocs[col][row]);
            }
            System.out.println();
        }
    }

    private static String[] buildColonneScore(int score, int hauteur) {
        String[] col = new String[hauteur];
        for (int i = 0; i < hauteur; i++) col[i] = " ".repeat(LARGEUR_SCORE);
        col[0] = padDroit("Score", LARGEUR_SCORE);
        col[1] = padDroit(String.valueOf(score), LARGEUR_SCORE);
        return col;
    }

    private static void afficherSeparateurs(int n) {
        int totalCarte = LARGEUR_CARTE + 2;
        int milieu     = totalCarte / 2;

        StringBuilder sb1 = new StringBuilder(" ".repeat(LARGEUR_SCORE));
        StringBuilder sb2 = new StringBuilder(" ".repeat(LARGEUR_SCORE));
        for (int col = 0; col < n; col++) {
            if (col > 0) { sb1.append(SEP); sb2.append(SEP); }
            sb1.append(" ".repeat(milieu)).append("||").append(" ".repeat(totalCarte - milieu - 2));
            sb2.append(" ".repeat(milieu)).append("\\/").append(" ".repeat(totalCarte - milieu - 2));
        }
        System.out.println(sb1);
        System.out.println(sb2);
    }


    //  BLOCS DE CARTES                                                    //


    private static String[][] buildBlocs(Plateau plateau, String ligne, int n) {
        String[][] blocs = new String[n][];
        for (int i = 0; i < n; i++) {
            Carte carte = getEmplacement(plateau, ligne, i).getCarte();
            String etiquette = ligne.equals("joueur") ? "B" + (i+1) : "A" + (i+1);
            blocs[i] = buildBloc(carte, etiquette);
        }
        return blocs;
    }

    private static String[] buildBloc(Carte carte, String etiquette) {
        if (carte == null)                  return blocVide(etiquette);
        if (carte instanceof CarteAnimal a) return blocAnimal(a);
        return blocObstacle(carte);
    }

    /** Emplacement vide : bordures en étoiles */
    private static String[] blocVide(String etiquette) {
        int L = LARGEUR_CARTE;
        return new String[]{
            "*" + "*".repeat(L) + "*",
            "*" + " ".repeat(L) + "*",
            "*" + padCentre(etiquette, L) + "*",
            "*" + " ".repeat(L) + "*",
            "*" + " ".repeat(L) + "*",
            "*" + " ".repeat(L) + "*",
            "*" + "*".repeat(L) + "*"
        };
    }

    /** CarteAnimal : bordures en tirets */
    private static String[] blocAnimal(CarteAnimal c) {
        int L = LARGEUR_CARTE;
        return new String[]{
            "*" + "-".repeat(L) + "*",
            "|" + padCentre(tronquer(c.getNom(), L), L) + "|",
            "|" + "-".repeat(L) + "|",
            "|" + padGauche("PV:  " + c.getPointsDeVie(), L) + "|",
            "|" + padGauche("Att: " + c.getAttaque(), L) + "|",
            "|" + padGauche(c.estVolant() ? "Volant" : "", L) + "|",
            "*" + "-".repeat(L) + "*"
        };
    }

    /** CarteObstacle : bordures en tirets, pas d'attaque */
    private static String[] blocObstacle(Carte c) {
        int L = LARGEUR_CARTE;
        return new String[]{
            "*" + "-".repeat(L) + "*",
            "|" + padCentre(tronquer(c.getNom(), L), L) + "|",
            "|" + "-".repeat(L) + "|",
            "|" + padGauche("PV:  " + c.getPointsDeVie(), L) + "|",
            "|" + " ".repeat(L) + "|",
            "|" + " ".repeat(L) + "|",
            "*" + "-".repeat(L) + "*"
        };
    }


    //  MAIN DU JOUEUR + PIOCHE                                            //


    public static void afficherMainEtPioche(List<CarteAnimal> main, int nbCartespioche) {
        // Largeur de la zone main (4 cartes max + séparateurs)
        int largeurMain = 4 * (LARGEUR_CARTE + 2) + 3 * SEP.length() + LARGEUR_SCORE;
        String titrePioche = "*-----------*";
        String corpsPioche = "|           |";
        String nbStr       = "|" + padCentre(String.valueOf(nbCartespioche), 11) + "|";
        String cartesStr   = "|" + padCentre("cartes", 11) + "|";

        System.out.println("  Votre main :");

        // Affiche les cartes de la main sur une ligne, pioche à droite
        if (main.isEmpty()) {
            System.out.println("    (aucune carte en main)");
        } else {
            for (int i = 0; i < main.size(); i++) {
                CarteAnimal c = main.get(i);
                String volant = c.estVolant() ? "  Volant" : "";
                String sang   = c.getGouttesDeSang() > 0
                    ? "  Sang: " + c.getGouttesDeSang() : "  Sang: 0";
                String os     = c.getOs() > 0
                    ? "  Os: " + c.getOs() : "  Os: 0";

                String ligne = String.format(
                    "    %d. %-12s  PV: %-2d  Att: %-2d %s %s %s",
                    i + 1,
                    tronquer(c.getNom(), 12),
                    c.getPointsDeVie(),
                    c.getAttaque(),
                    sang,
                    os,
                    volant
                );

                // Colonne pioche à droite sur les 4 premières lignes
                switch (i) {
                    case 0 -> System.out.println(padDroit(ligne, largeurMain) + "  " + titrePioche);
                    case 1 -> System.out.println(padDroit(ligne, largeurMain) + "  " + corpsPioche);
                    case 2 -> System.out.println(padDroit(ligne, largeurMain) + "  " + nbStr);
                    case 3 -> System.out.println(padDroit(ligne, largeurMain) + "  " + cartesStr);
                    default -> System.out.println(ligne);
                }
            }
            // Lignes restantes de la pioche si main < 4 cartes
            if (main.size() < 2) System.out.println(padDroit("", largeurMain) + "  " + corpsPioche);
            if (main.size() < 3) System.out.println(padDroit("", largeurMain) + "  " + nbStr);
            if (main.size() < 4) System.out.println(padDroit("", largeurMain) + "  " + cartesStr);
            // Fermeture pioche
            System.out.println(padDroit("", largeurMain) + "  " + corpsPioche);
            System.out.println(padDroit("", largeurMain) + "  " + titrePioche);
        }
    }


    //  ACTIONS DISPONIBLES                                                //


    public static void afficherActions(boolean aPioche) {
        System.out.println("Actions possibles :");
        System.out.println("  [fin]                            Terminer votre tour");
        if (!aPioche) {
            System.out.println("  [piocher]                        Piocher une carte");
        }
        System.out.println("  [placer <num carte> <position>]  Placer une carte (ex: placer 2 B1)");
        System.out.print("$ ");
    }


    //  MESSAGES D'ATTAQUE                                                 //


    public static void afficherMessageAttaque(String message) {
        System.out.println("  >> " + message);
    }

    public static void afficherResumeTour(List<String> messages) {
        System.out.println();
        System.out.println("--- Résolution des attaques ---");
        if (messages.isEmpty()) {
            System.out.println("  Aucune attaque ce tour.");
        } else {
            for (String msg : messages) afficherMessageAttaque(msg);
        }
        System.out.println("-------------------------------");
    }


    //  MESSAGES D'ERREUR / INFO                                          //


    public static void afficherErreur(String message) {
        System.out.println("  [Erreur] " + message);
    }

    public static void afficherInfo(String message) {
        System.out.println("  " + message);
    }

    public static void afficherTitre(String titre, int numeroPartie) {
        System.out.println();
        System.out.println("========================================");
        System.out.println("  " + titre + " - Partie " + numeroPartie + "/3");
        System.out.println("========================================");
    }

    public static void afficherVictoire(boolean joueurGagne) {
        System.out.println();
        if (joueurGagne) {
            System.out.println("  *** Vous avez gagné cette partie ! ***");
        } else {
            System.out.println("  *** Vous avez perdu cette partie... ***");
        }
    }


    //  UTILITAIRES PRIVÉS                                                 //


    private static Emplacement getEmplacement(Plateau plateau, String ligne, int i) {
        return switch (ligne) {
            case "prochain"   -> plateau.getEmplacementProchain(i);
            case "adversaire" -> plateau.getEmplacementAdversaire(i);
            default           -> plateau.getEmplacementJoueur(i);
        };
    }

    private static String padCentre(String s, int largeur) {
        if (s.length() >= largeur) return s.substring(0, largeur);
        int gauche = (largeur - s.length()) / 2;
        int droite = largeur - s.length() - gauche;
        return " ".repeat(gauche) + s + " ".repeat(droite);
    }

    private static String padGauche(String s, int largeur) {
        if (s.length() >= largeur) return s.substring(0, largeur);
        return " " + s + " ".repeat(largeur - s.length() - 1);
    }

    private static String padDroit(String s, int largeur) {
        if (s.length() >= largeur) return s;
        return s + " ".repeat(largeur - s.length());
    }

    private static String tronquer(String s, int max) {
        return s.length() > max ? s.substring(0, max) : s;
    }
}
