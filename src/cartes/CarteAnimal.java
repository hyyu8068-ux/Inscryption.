package cartes;


public class CarteAnimal extends Carte {
    // Les attributs spécifiques aux animaux (ceux de la classe Carte sont déjà hérités)
    private int attaque;
    private int gouttesDeSang;
    private int os;
    private boolean volant;


    // Le Constructeur d'un Animal
    public CarteAnimal(String nom, int attaque, int pointsDeVie, int gouttesDeSang, int os, boolean volant) {
        // 'super' appelle le constructeur de la classe mère (Carte) pour initialiser le nom et les PV
        super(nom, pointsDeVie);

        // On initialise le reste
        this.attaque = attaque;
        this.gouttesDeSang = gouttesDeSang;
        this.os = os;
        this.volant = volant;
    }

    // --- Les "Getters" spécifiques à l'animal ---

    public int getAttaque() {
        return this.attaque;
    }

    public int getGouttesDeSang() {
        return this.gouttesDeSang;
    }

    public int getOs() {
        return this.os;
    }

    public boolean estVolant() {
        return this.volant;
    }

}