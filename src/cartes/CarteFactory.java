package cartes;

public class CarteFactory {
    // Méthode pour générer un Loup
    public static CarteAnimal creerLoup() {
        // Paramètres : nom, attaque, pointsDeVie, gouttesDeSang, os, volant
        return new CarteAnimal("Loup", 3, 2, 2, 0, false);
    }

    // Méthode pour générer un Écureuil
    public static CarteAnimal creerEcureuil() {
        return new CarteAnimal("Ecureuil", 0, 1, 0, 0, false);
    }

    // Méthode pour générer une Hermine
    public static CarteAnimal creerHermine() {
        return new CarteAnimal("Hermine", 1, 3, 1, 0, false);
    }

    public static CarteAnimal creeChat(){
        return  new CarteAnimal(  "Chat" , 0, 1,1,0,false);
    }

    public static CarteAnimal creeGrizzly(){
        return new CarteAnimal("Grizzly",4,6,3,0,false);
    }

    public static CarteAnimal creeCoyote(){
        return new CarteAnimal("Coyote",2,1,0,4,false);
    }

    public static CarteAnimal creeMoineau(){
        return new CarteAnimal("Moineau",1,2,1,0,true);
    }

    public static CarteAnimal creeCorbeau(){
        return new CarteAnimal("Corbeau",2,3,2,0,true);
    }

    public static CarteAnimal creeLouveteau(){
        return new CarteAnimal("Louveteau",1,1,1,0,false);
    }

    public  static  CarteAnimal creePunaise(){
        return new CarteAnimal("Punaise",1,2,0,2,false);
    }

}
