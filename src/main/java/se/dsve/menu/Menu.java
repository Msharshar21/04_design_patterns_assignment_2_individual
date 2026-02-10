package se.dsve.menu;

import se.dsve.character.Player;
import se.dsve.character.BaseWeapon;
import se.dsve.game.Difficulty;
import se.dsve.game.GameEngine;
import se.dsve.shop.Shop;
import se.dsve.utils.InputHandler;

public class Menu {
    private final int MAX_LEVEL = 10;
    private int EXIT_CHOICE = 9;

    private final Shop shop = new Shop();

    public void start(Player player, GameEngine gameEngine) {
        int choice = 0;
        while (choice != EXIT_CHOICE) {
            mainChoices();
            choice = InputHandler.getInt(0, 10);
            choiceHandler(choice, player, gameEngine);

            if (isDead(player)) {
                System.out.println("Do you want to play again? [y/n]");
                String playAgain = InputHandler.getString();
                if (playAgain.equalsIgnoreCase("y")) {
                    resetPlayerStats(player, gameEngine);
                    System.out.println("Your back in the game!");
                    choice = 0;
                } else {
                    System.out.println("Thanks for playing, sucker!");
                    break;
                }
            }

            if (player.getLevel() >= MAX_LEVEL) {
                System.out.println("Congratulations! You have reached level 10 and have won the game!");
                System.out.println("Do you want to play again? [y/n]");
                String playAgain = InputHandler.getString();
                if (playAgain.equalsIgnoreCase("y")) {
                    resetPlayerStats(player, gameEngine);
                    System.out.println("Your back in the game!");
                    choice = 0;
                } else {
                    System.out.println("Thanks for playing, Champ!");
                    break;
                }

            }
        }
    }

    private static boolean isDead(Player player) {
        return player.getCurrentHp() <= 0;
    }

    private void mainChoices() {
        System.out.println("[1] - Go on adventure");
        System.out.println("[2] - Show info about player");
        System.out.println("[3] - Go to the Shop");
        System.out.println("[8] - Change difficulty");
        System.out.println("[9] - EXIT GAME");
    }

    public void choiceHandler(int choice, Player player, GameEngine gameEngine) {
        switch (choice) {
            case 1:
                System.out.println("Going on an adventure");
                gameEngine.gameLoop(player);
                break;
            case 2:
                System.out.println("Show player info");
                showPlayerInfo(player);
                break;
            case 3:
                System.out.println("Go to the Shop");
                shop.menu(player);
                break;
            case 8:
                System.out.println("Change difficulty");
                setDifficulty(gameEngine, player);
                break;
            case 9:
                System.out.println("EXIT GAME");
                break;
            default:
                System.out.println("Wrong input!");
                break;
        }
    }

    public void showPlayerInfo(Player player) {
        System.out.println("Name: " + player.getName());
        System.out.println("Level: " + player.getLevel());
        System.out.println("XP: " + player.getXp());
        System.out.println("Current/Total HP: " + player.getTotalHp() + "/" + player.getCurrentHp());
        System.out.println("Gold: " + player.getGoldAmount());
        System.out.println("Weapon: " + player.getWeapon().getName());
        System.out.println("Weapon Damage: " + player.getWeapon().getDamage());
    }

    public void setDifficulty(GameEngine gameEngine, Player player) {
        System.out.println("Set difficulty");
        System.out.println("[1] - Easy");
        System.out.println("[2] - Medium");
        System.out.println("[3] - Hard");
        int choice = InputHandler.getInt(1, 3);
        Difficulty difficulty = switch (choice) {
            case 1 -> Difficulty.EASY;
            case 2 -> Difficulty.MEDIUM;
            case 3 -> Difficulty.HARD;
            default -> {
                System.out.println("Wrong input!");
                yield null;
            }
        };

        if (difficulty != null) {
            gameEngine.setDifficulty(difficulty);
            player.setTotalHp(difficulty.getStartHp());
            player.setCurrentHp(difficulty.getStartHp());
            player.getWeapon().setDamage(difficulty.getWeaponDamage());
        }
    }

    private void resetPlayerStats(Player player, GameEngine gameEngine) {
        player.setLevel(1);
        player.setXp(0);
        player.setTotalHp(gameEngine.getStartHP());
        player.setCurrentHp(gameEngine.getStartHP());
        player.setGoldAmount(0);
        String weaponName = player.getWeapon().getName();
        player.setWeapon(new BaseWeapon(weaponName, gameEngine.getWeaponDamage()));
    }
}
