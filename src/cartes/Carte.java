package cartes;

public abstract class Carte {
    // Les attributs (en 'private' pour qu'ils ne soient pas modifiés n'importe comment)
    private String nom;
    private int pointsDeVie;

    // Le Constructeur : c'est lui qui initialise la carte quand on la crée
    public Carte(String nom, int pointsDeVie) {
        this.nom = nom;
        this.pointsDeVie = pointsDeVie;
    }

    //  Les "Getters" (pour lire les informations de la carte depuis l'extérieur)

    public String getNom() {
        return this.nom;
    }

    public int getPointsDeVie() {
        return this.pointsDeVie;
    }

    // --- Les méthodes d'action ---

    // Permet à la carte de perdre des points de vie quand elle est attaquée
    public void recevoirDegats(int degats) {
        this.pointsDeVie = this.pointsDeVie - degats;

        // On s'assure que les PV ne descendent pas en dessous de zéro
        if (this.pointsDeVie < 0) {
            this.pointsDeVie = 0;
        }
    }

    // Vérifie si la carte est encore en vie
    public boolean estVivante() {
        return this.pointsDeVie > 0;
    }
}