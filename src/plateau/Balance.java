package plateau;

public class Balance {

    private int score;
    // score de la partie 0
    public Balance(){
        this.score = 0 ;
    }

    //quand animaux du joueur attaque  l adversaire

    public void  ajouterPointsJoueur(int points){
        this.score = this.score +  points;
    }

    // quand animaux adversaire  attaque joueur
    public void  ajouterPointsAdversaire(int points){
        this.score=this.score - points;
    }

    // on recupere le score
    public  int getScore(){
        return this.score;
    }
    // on verifier la victoire si => 5 joueur gagne ; sinon adversaire
    public  boolean  verifierVictoire(){
        if (this.score >= 5 || this.score <= -5) {
            return  true;

        }
        return false;

    }
    // on recupere le vainqueur en fonctionne du score
    public String getVainqueur(){
        if (this.score >= 5){
            return "Joueur";
            
        } else if (this.score <= -5) {
            return "Adversaire";

            
        }else {
            return " Aucun (partie  en cours )";
        }
    }

}


