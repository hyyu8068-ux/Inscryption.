import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Partie
{
    private int numero;
    private Plateau plateau;
    private Balance balance;
    private Joueur joueur;
    private Adversaire adversaire;
    private Scanner scanner;

    public Partie ( int numero, Joueur joueur, Adversaire adversaire )
    {
        this.numero = numero;
        this.joueur = joueur;
        this.adversaire = adversaire;
        this.plateau = new Plateau();
        this.balance = new Balance();
        this.scanner = new Scanner(System.in);
    }

    public void initialiser()
    {
        plateau.getEmplacementJoueur(1).setCarte(FabriqueCartes.créerRocher());
        joueur.initialiserMain();
        adversaire.initialiserMain();
    }

    public boolean jouer()
    {
        Affichage.afficherTitre("Inscryption", numero);
        initialiser();
        while (!balance.estTerminée())
        {
            adversaire.annoncerProchainTour(plateau);
            jouerTourJoueur();
            if (balance.estTerminée()) break;
            jouerTourAdversaire();
        }
        boolean joueurGagne = balance.getScore() >= 5;
        Affichage.afficherVictoire(joueurGagne);
        return joueurGagne;
    }

    private void jouerTourJoueur()
    {
        joueur.resetTour();
        boolean tourTermine = false;
        while (!tourTermine)
        {
            Affichage.afficherTour(plateau, balance.getScore(),
                    joueur.getMain(), joueur.getPioche().getNbCartes(), joueur.aPioche());
            String commande = scanner.nextLine().trim().toLowerCase();
            // Si le joueur tape "fin" le tour se termine et on sort de la boucle
            if (commande.equals("fin"))
            {
                tourTermine = true;
            }
            // Si le joueur tape "piocher" , on vérifie qu'il n'a pas déjà pioché ce tour
            // et que la pioche n'est pas vide puis on pioche
            else if (commande.equals("piocher"))
            {
                if (joueur.aPioche())
                {
                    Affichage.afficherErreur("Vous avez déjà pioché ce tour.");
                }
                else if (joueur.getPioche().estVide())
                {
                    Affichage.afficherErreur("La pioche est déjà vide.");
                }
                else { joueur.piocher(); }
            }
            // Si la commande commence par "placer " , on délègue tout au traitement du placement à
            // traiterPlacement().
            else if (commande.startsWith("placer "))
            {
                traiterPlacement(commande);
            }
            // Tout autre commande non reconnue affiche un message d'erreur mais la boucle continue
            else { Affichage.afficherErreur("Commande invalide. Utiliser : fin, piocher, placer"); }
        }
        // Une fois le tour terminé, les cartes du joueur attaquent et un résumé des attaques est affiché
        List<String> message = résoudreAttaquesJoueur();
        Affichage.afficherResumeTour(message);
    }

    private void traiterPlacement(String commande)
    {
        // Découpe la commande en 3 morceaux.
        // Si le joueur n'a pas tapé exactement 3 mots on affiche erreur et on arrête
        String[] parties = commande.split(" ");
        if (parties.length != 3)
        {
            Affichage.afficherErreur("Format invalide. Exemple : placer 2 B1");
            return;
        }
        // Convertit le 2ème mot en nombre ( exemple : "2" -> index 1 ) Si ce n'est pas un nombre
        // on affiche alors un message d'erreur
        int indexCarte;
        try { indexCarte = Integer.parseInt(parties[1]) - 1; }
        catch (NumberFormatException e)
        { Affichage.afficherErreur("Le numéro de cette carte doit être un nombre"); return; }
        // Vérifie que le numéro correspond bien à une carte qui existe dans la main du joueur
        if (indexCarte < 0 || indexCarte >= joueur.getMain().size())
        {
            Affichage.afficherErreur("Numéro de carte invalide.");
            return;
        }
        // On récupère la position et on la normalise pour éviter les erreurs de casse
        String position = parties[2].toUpperCase();
        // On s'assure que la position tapée est bien une des 4 colonnes valides du plateau
        if (!position.matches("B[1-4]"))
        {
            Affichage.afficherErreur("Position invalide. Utiliser B1, B2, B3 ou B4");
            return;
        }
        // On extrait le numéro de la colonne utilisable par Plateau depuis
        // la position tapée par le joueur
        int colonne = Integer.parseInt(position.substring(1)) - 1;
        Emplacement emp = plateau.getEmplacementJoueur(colonne);
        // On vérifie que la case choisie est bien libre avant d'essayer d'y poser une carte
        if (!emp.estLibre())
        {
            Affichage.afficherErreur("Cet emplacement est déjà occupé.");
            return;
        }
        // On récupère l'objet carte que le joueur veut poser pour pouvoir vérifier son coût
        CarteAnimal carte = joueur.getMain().get(indexCarte);
        // On compte les cartes sacrifiables disponibles pour savoir si le joueur
        // peut payer le coût en sang
        int nbCartesJoueurPlateau = compterCartesJoueurPlateau();
        if (!joueur.peutPoser(carte, nbCartesJoueurPlateau))
        {
            // On vérifie que le joueur a les ressources nécessaires pour poser la
            // carte et on lui indique ce qu'il lui manque
            if (carte.getCoutSang() > 0)
                Affichage.afficherErreur("Pas assez de cartes à sacrifier ( besoin de " + carte.getCoutSang() + ").");
            else
                Affichage.afficherErreur("Pas assez d'os ( besoin de " + carte.getCoutOs() + ").");
            return;
        }
        // Si la carte coûte du sang, on lance le processus de sacrifice avant de la poser
        if (carte.getCoutSang() > 0)
        {
            demanderSacrifices(carte.getCoutSang());
        }
        // Puis on place la carte sur le Plateau et on confirme au joueur
        joueur.jouerCarte(indexCarte, colonne, plateau);
        Affichage.afficherInfo("Carte placée en " + position + ".");
    }
    private void demanderSacrifices(int nbSacrifices)
    {
        // On initialise le compteur et on rentre dans la boucle qui va demander un sacrifice un par iun
        int restants = nbSacrifices;
        while ( restants > 0 )
        {
            Affichage.afficherInfo("Choisissez une caret à sacrifier (ex : sacrifier B2) , reste : " + restants);
            System.out.print("$");
            String cmd = scanner.nextLine().trim().toLowerCase();
            // Si le joueur ne tapas pas une commande sacrifice valide, on affiche une erreur et on recomece
            if (!cmd.startsWith("sacrifier "))
            {
                Affichage.afficherErreur("Format invalide. Exemple : sacrifier B2");
                continue;;
            }
            // On récupère et valide la position choisie par le joueur pour le sacrifice
            String pos = cmd.split(" ")[1].toUpperCase();
            if (!pos.matches("B[1-4]"))
            {
                Affichage.afficherErreur("Position invalide. Utilisez B1 à B4.");
                continue;
            }
            // On vérifie qu'il y a bien une carte animale à sacrifier sur la case choisie
            int col = Integer.parseInt(pos.substring(1)) -1;
            Emplacement emp = plateau.getEmplacementJoueur(col);
            if (emp.estLibre() || !(emp.getCarte() instanceof CarteAnimal))
            {
                Affichage.afficherErreur("Pas de carte animale à sacrifier içi.");
                continue;
            }
            // Le sacrifice est validée, on le fait et on décrémente le compteur
            // jusqu'a ce que tous les sacrifices soit fait
            joueur.sacrifier(col, plateau);
            restants--;

        }
    }

    private int compterCartesJoueurPlateau()
    {
        // On parcourt toutes les cases du joueur et on compte celles qui ont une carte animale
        int count = 0;
        for (int i = 0; i < plateau.getNbEmplacements(); i++)
        {
            // On vérifie que la case n'est pas vide et qu'elle contient bien une CarteAnimal
            // et pas un rocher par exemple
            if (!plateau.getEmplacementJoueur(i).estLibre() &&
                    plateau.getEmplacementJoueur(i).getCarte() instanceof CarteAnimal)
                count++;
        }
        return count;
    }

    private List<String> résoudreAttaquesJoueur()
    {
        // On crée la liste de messages qui sera affichée à la fin du tour pour résumer les attaques
        List<String> messages = new ArrayList<>();
        // On parcourt toutes les colonnes du plateau une par une
        for (int i = 0; i < plateau.getNbEmplacements(); i++)
        {
            Emplacement empJoueur = plateau.getEmplacementJoueur(i);
            // Si la case du joueur est vide ou contient un obstacle on passe à la colonne suivante
            if (empJoueur.estLibre() || !(empJoueur.getCarte() instanceof CarteAnimal)) continue;
            CarteAnimal attaquant = (CarteAnimal) empJoueur.getCarte();
            Emplacement empAdv = plateau.getEmplacementAdversaire(i);
            // Si la carte est volante ou que la case adverse en face est vide
            // elle attaque directement la balance et on marque un point pour le joueur
            if (attaquant.isVolant() || empAdv.estLibre())
            {
                balance.ajouterPointsJoueur(attaquant.getAttaque());
                messages.add(attaquant.getNom() + " (B" + (i+1) + ") attaque directement -> +" + attaquant.getAttaque() + " point(s) pour vous");
            }
            else
            {
                // Sinon la carte attaque la carte adverse qui est en face d'elle
                Carte cible = empAdv.getCarte();
                attaquant.attaquer(cible);
                messages.add(attaquant.getNom() + " attaque " + cible.getNom() + " -> " + attaquant.getAttaque() + " dégât(s)");
                // Si la carte adverse est morte après l'attaque on la retire du plateau
                // et on donne un os au joueur comme récompense
                if (cible.estMorte())
                {
                    empAdv.retirerCarte();
                    joueur.ajouterOs(1);
                    messages.add("  " + cible.getNom() + " est mort !");
                }
            }
            // Si la carte attaquante est aussi morte après le combat on la retire également
            if (attaquant.estMorte()) empJoueur.retirerCarte();
        }
        return messages;
    }

    private void jouerTourAdversaire()
    {
        // L'adversaire pioche une carte puis place ses cartes annoncées sur le plateau
        adversaire.piocher();
        adversaire.jouerTour(plateau);
        // Ensuite les cartes de l'adversaire attaquent et on affiche le résumé du tour
        List<String> messages = résoudreAttaquesAdversaire();
        Affichage.afficherResumeTour(messages);
    }

    private List<String> résoudreAttaquesAdversaire()
    {
        // Même logique que résoudreAttaquesJoueur() mais pour les cartes de l'adversaire
        List<String> messages = new ArrayList<>();
        for (int i = 0; i < plateau.getNbEmplacements(); i++)
        {
            Emplacement empAdv = plateau.getEmplacementAdversaire(i);
            // Si la case adverse est vide ou contient un obstacle on passe à la colonne suivante
            if (empAdv.estLibre() || !(empAdv.getCarte() instanceof CarteAnimal)) continue;
            CarteAnimal attaquant = (CarteAnimal) empAdv.getCarte();
            Emplacement empJoueur = plateau.getEmplacementJoueur(i);
            // Si la carte adverse est volante ou que la case du joueur en face est vide
            // elle attaque directement la balance et on marque un point pour l'adversaire
            if (attaquant.isVolant() || empJoueur.estLibre())
            {
                balance.ajouterPointsAdversaire(attaquant.getAttaque());
                messages.add(attaquant.getNom() + " (A" + (i+1) + ") attaque directement -> +" + attaquant.getAttaque() + " point(s) pour l'adversaire");
            }
            else
            {
                // Sinon elle attaque la carte du joueur qui est en face
                Carte cible = empJoueur.getCarte();
                attaquant.attaquer(cible);
                messages.add(attaquant.getNom() + " attaque " + cible.getNom() + " -> " + attaquant.getAttaque() + " dégât(s)");
                // Si la carte du joueur est morte on la retire du plateau
                if (cible.estMorte())
                {
                    empJoueur.retirerCarte();
                    messages.add("  " + cible.getNom() + " est mort !");
                }
            }
            // Si la carte attaquante adverse est aussi morte après le combat on la retire aussi
            if (attaquant.estMorte()) empAdv.retirerCarte();
        }
        return messages;
    }
}
