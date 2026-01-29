package se.dsve.shop;

import se.dsve.character.Player;
import se.dsve.utils.InputHandler;

public class Shop {
    private static final int weaponUpgradeCost = 75;
    private static final int hpRestoreCost = 100;

    private static void ui(Player player) {
        System.out.println("The Shopper");
        System.out.println(player.getName() + " have: " + player.getGoldAmount() + " gold.");
        System.out.println();
        System.out.println("[1] - Weapon +10% Damage | -" + weaponUpgradeCost + " gold");
        System.out.println("[2] - Restore 100% Health | -" + hpRestoreCost + " gold");
        System.out.println();
        System.out.println("[0] - Return to main menu");
    }

    public static void menu(Player player) {
        int choice = -1;
        while (choice != 0) {
            ui(player);
            choice = InputHandler.getInt(0, 2);
            switch (choice) {
                case 1 -> upgradeWeapon(player);
                case 2 -> restoreHp(player);
                case 0 -> System.out.println("Returning to main menu");
                default -> System.out.println("Wring input!");
            }
        }
    }

    private static void upgradeWeapon(Player player) {
        if(player.getGoldAmount() < weaponUpgradeCost) {
            System.out.println("Gold amount to low!");
            return;
        }
        player.upgradeWeaponInShop(weaponUpgradeCost);
        System.out.println("Weapon upgraded!");
    }

    private static void restoreHp(Player player) {
        if(player.getGoldAmount() < hpRestoreCost) {
            System.out.println("Gold amount to low!");
            return;
        }
        player.restoreHpInShop(hpRestoreCost);
        System.out.println("Health restored!");
    }
}
