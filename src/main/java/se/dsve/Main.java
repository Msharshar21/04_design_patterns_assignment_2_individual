package se.dsve;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import se.dsve.character.Player;
import se.dsve.character.BaseWeapon;
import se.dsve.character.WeaponComponent;
import se.dsve.game.*;
import se.dsve.menu.Menu;
import se.dsve.utils.InputHandler;

public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        System.out.println("Welcome to Adventure Awaits");
        GameEngine gameEngine = new GameEngine();

        int weaponDamage = gameEngine.getWeaponDamage();
        WeaponComponent weapon = createNewWeapon(weaponDamage);

        int startHp = gameEngine.getStartHP();
        Player player = createNewPlayer(startHp, weapon);

        gameEngine.addListener(new ConsoleUIListener());
        gameEngine.addListener(new AchievementSystem());
        gameEngine.addListener(new StatisticsTracker());

        Menu menu = new Menu();
        menu.start(player, gameEngine);

        logger.debug("Debug");
        logger.info("Info");
        logger.warn("Warn");
        logger.error("Error");
    }

    private static WeaponComponent createNewWeapon(int weaponDamage) {
        System.out.println("Give the weapon a suiting name: ");
        String weaponName = InputHandler.getString();

        return new BaseWeapon(weaponName, weaponDamage);
    }

    private static Player createNewPlayer(int startHp, WeaponComponent weapon) {
        System.out.println("Give the hero a proper name: ");
        String heroName = InputHandler.getString();

        return new Player(heroName, startHp, weapon);
    }
}
