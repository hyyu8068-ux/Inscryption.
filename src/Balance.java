public class Balance
{
    // score positif = joueur en avance
    // score négatif = adversaire en avance
    private int score;

    // départ score a zéro
    public Balance()
    {
        this.score = 0;
    }

    // joueur marque des points
    public void ajouterPointsJoueur(int points)
    {
        score += points;
    }

    // l'adversaire marque des points
    public void ajouterPointsAdversaire(int points)
    {
        score -= points;
    }

    // retourne true si l'un des deux atteint 5 points
    public boolean estTerminée()
    {
        return score >= 5 || score <= -5;
    }

    // retourne un des joueur qui a gagner
    public String gagnant()
    {
        if (score >= 5)
        {
            return "Joueur";
        }
        return "Adversaire";
    }

    // retourne la valeur du score actuel
    public int getScore()
    {
        return score;
    }

    // on remet score a 0
    public void reset()
    {
        score = 0;
    }
}
