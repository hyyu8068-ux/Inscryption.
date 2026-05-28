package plateau;

public  class Plateau {

    private Emplacement[] ligneJoueur;
    private Emplacement[] ligneAdversaire;
    private Emplacement[] ligneProchain;


    public Plateau(){

        this.ligneJoueur = new Emplacement[4];
        this.ligneAdversaire= new Emplacement[4];
        this.ligneProchain = new Emplacement[4];

        for (int i = 0 ; i  < 4 ; i++){
            this.ligneJoueur[i] = new Emplacement();
            this.ligneAdversaire[i] = new Emplacement();
            this.ligneProchain[i]= new Emplacement();

        }

    }
      //methode pour recupere un cas en particulier

    public Emplacement getEmplacementJoueur(int index){
        return this.ligneJoueur[index];
    }

    public Emplacement getEmplacementAdversaire(int index){
        return this.ligneAdversaire[index];
    }

    public Emplacement getEmplacementProchain(int index){
        return this.ligneProchain[index];
    }
}