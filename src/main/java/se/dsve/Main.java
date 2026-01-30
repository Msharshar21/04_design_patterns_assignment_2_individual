package se.dsve;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import se.dsve.character.Player;
import se.dsve.character.Weapon;
import se.dsve.game.GameEngine;
import se.dsve.menu.Menu;
import se.dsve.utils.InputHandler;

public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);
    public static void main(String[] args) {
        System.out.println("Welcome to Adventure Awaits");
        GameEngine gameEngine = new GameEngine();

        // Skapa ett vapen
        int weaponDamage = gameEngine.getWeaponDamage();
        Weapon weapon = createNewWeapon(weaponDamage);

        // Skapa en karaktär
        int startHp = gameEngine.getStartHP();
        Player player = createNewPlayer(startHp, weapon);

        // Starta spelet
        Menu menu = new Menu();
        menu.start(player, gameEngine);

        logger.debug("Debug");
        logger.info("Info");
        logger.warn("Warn");
        logger.error("Error");
    }

    private static Weapon createNewWeapon (int weaponDamage){
        System.out.println("Give the weapon a suiting name: ");
        String weaponName = InputHandler.getString();

        return new Weapon(weaponName, weaponDamage);
    }

    private static Player createNewPlayer(int startHp, Weapon weapon){
        System.out.println("Give the hero a proper name: ");
        String heroName = InputHandler.getString();

        return new Player(heroName, startHp, weapon);
    }
}
