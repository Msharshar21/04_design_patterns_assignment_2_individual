package se.dsve;

import se.dsve.character.Player;
import se.dsve.character.Weapon;
import se.dsve.game.GameEngine;
import se.dsve.menu.Menu;
import se.dsve.utils.InputHandler;

public class Main {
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
