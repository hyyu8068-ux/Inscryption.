import java.util.ArrayList;
import java.util.List;

public class FabriqueCartes {

    public static CarteAnimal créerChat() {
        return new CarteAnimal("Chat", 1, 0, 1, 0, false);
    }

    public static CarteAnimal créerGrizzly() {
        return new CarteAnimal("Grizzly", 6, 4, 3, 0, false);
    }

    public static CarteAnimal créerCoyote() {
        return new CarteAnimal("Coyote", 1, 2, 0, 4, false);
    }

    public static CarteAnimal créerMoineau() {
        return new CarteAnimal("Moineau", 2, 1, 1, 0, true);
    }

    public static CarteAnimal créerCorbeau() {
        return new CarteAnimal("Corbeau", 3, 2, 2, 0, true);
    }

    public static CarteAnimal créerÉcureuil() {
        return new CarteAnimal("Ecureuil", 1, 0, 0, 0, false);
    }

    public static CarteAnimal créerHermine() {
        return new CarteAnimal("Hermine", 3, 1, 1, 0, false);
    }

    public static CarteAnimal créerLouveteau() {
        return new CarteAnimal("Louveteau", 1, 1, 1, 0, false);
    }

    public static CarteAnimal créerLoup() {
        return new CarteAnimal("Loup", 2, 3, 2, 0, false);
    }

    public static CarteAnimal créerPunaise() {
        return new CarteAnimal("Punaise", 2, 1, 0, 2, false);
    }

    public static CarteObstacle créerRocher() {
        return new CarteObstacle("Rocher", 5);
    }

    public static CarteObstacle créerSapin() {
        return new CarteObstacle("Sapin", 3);
    }


    // On créer 15 carte ou il aura 10 écureuil, 2 louveteaux, 2 hermines et un chat
    public static List<CarteAnimal> créerPiocheDepart() {
        List<CarteAnimal> pioche = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            pioche.add(créerÉcureuil());
        }
        for (int i = 0; i < 2; i++) {
            pioche.add(créerLouveteau());
        }
        for (int i = 0; i < 2; i++) {
            pioche.add(créerHermine());
        }
        pioche.add(créerChat());
        return pioche;
    }
}
