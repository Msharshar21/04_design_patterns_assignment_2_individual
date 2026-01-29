package se.dsve.game;

import se.dsve.character.Player;
import se.dsve.monster.Boss;
import se.dsve.monster.Monster;
import se.dsve.utils.InputHandler;

import java.util.Random;

public class GameEngine {
    private int startHP = 100;
    private int levelXp = 50;
    private int weaponDamage = 10;
    private boolean isGameStarted = false;


    public void setDifficulty(int startHP, int levelXp, int weaponDamage) {
        if (isGameStarted) {
            System.out.println("Cannot change difficulty while game is running!");
        } else {
            this.startHP = startHP;
            this.levelXp = levelXp;
            this.weaponDamage = weaponDamage;
        }
    }

    public void startGame() {
        isGameStarted = true;
    }

    public void endGame() {
        isGameStarted = false;
    }

    public void gameLoop(Player player) {
        startGame();
        while (isGameStarted) {
            System.out.println("[1] - Go to Forrest");
            System.out.println("[2] - Go to Cave");
            System.out.println("[3] - Go to Castle");
            System.out.println("[4] - Go to burning Hell");
            System.out.println("[0] - Return to main menu");
            int choice = InputHandler.getInt(0, 4);
            switch (choice) {
                case 1 -> forrest(player);
                case 2 -> cave(player);
                case 3 -> castle(player);
                case 4 -> hell(player);
                case 0 -> {
                    endGame();
                    System.out.println("Exiting menu");
                }
                default -> System.out.println("Wrong input!");
            }
            if (player.getLevel() >= 10) {
                endGame();
                System.out.println("You have reached level 10! You win!");
            }
            if (player.getCurrentHp() <=0) {
                endGame();
                System.out.println("You have died! You lose!");
            }
        }
    }

    public int getStartHP() {
        return startHP;
    }

    public int getLevelXp() {
        return levelXp;
    }

    public int getWeaponDamage() {
        return weaponDamage;
    }

    public boolean isGameStarted() {
        return isGameStarted;
    }

    // TODO: Behövs player?
    public void increaseLevelXp(Player player) {
        this.levelXp = this.levelXp + 10;
    }

    public void forrest(Player player) {
        System.out.println("You are in a forrest. It's dark and scary. You hear a sound from the bushes.");
        startAdventure(player);
    }

    public void cave(Player player) {
        System.out.println("You enter a cave. You hear a sound from the darkness.");
        startAdventure(player);
    }

    public void castle(Player player) {
        System.out.println("You are in front of a castle. You hear a sound from the other side of the gate.");
        startAdventure(player);
    }

    public void hell(Player player) {
        System.out.println("You are in hell. It's burning everywhere and smells like death.  You hear a sound from the darkness.");
        startAdventure(player);
    }

    private void startAdventure(Player player) {
        if (meetMonster()) {
            fight(player);
        } else {
            findTreasureWithoutMonster(player);
        }
    }

    private boolean meetMonster() {
        /* 90% chance of meeting a monster */
        Random rnd = new Random();
        int number = rnd.nextInt(101);
        return number > 10;
    }

    private void fight(Player player) {
        // 10% chance of meeting a Boss
        if (meetBoss()) {
            fightBoss(player);
        } else {
            fightMonster(player);
        }
    }

    private boolean meetBoss() {
        /* 10% chance of meeting a Boss */
        return !meetMonster();
    }

    private void fightBoss(Player player) {
        System.out.println("A boss appears!");
        Boss boss = createBoss();
        System.out.println(
                "Boss: " + boss.getName() + " HP: " + boss.getHp() + " vs "
                        + player.getName() + " HP: " + player.getCurrentHp()
        );
        int round = 1;
        while (player.getCurrentHp() > 0 && boss.getHp() > 0) {
            System.out.println("Round " + round++);
            player.attack(boss);
            int monsterHealth = boss.getHp();
            if (monsterHealth <= 0) {
                monsterHealth = 0;
            }
            System.out.println(
                    "Boss: " + boss.getName() + " HP: " + boss.getHp() + " vs "
                            + player.getName() + " HP: " + player.getCurrentHp()
            );

            if (monsterHealth > 0) {
                boss.specialAttack(player);
            }
            // delay 1000ms
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                // Hantera eventuellt avbrott här
                e.printStackTrace();
            }
            // Loop until either player or monster is dead
        }

        if (player.getCurrentHp() > 0) {
            victoryEarnings(player, boss.getXpReward(), boss.getGoldReward());
        } else {
            System.out.println("You lost the fight and died!");
        }
    }

    private void fightMonster(Player player) {
        System.out.println("A monster appears!");
        Monster monster = createMonster();
        System.out.println(
                "Monster: " + monster.getName() + " HP: " + monster.getHp() + " vs "
                        + player.getName() + " HP: " + player.getCurrentHp()
        );
        int round = 1;
        while (player.getCurrentHp() > 0 && monster.getHp() > 0) {
            System.out.println("Round " + round++);
            player.attack(monster);
            int monsterHealth = monster.getHp();
            if (monsterHealth <= 0) {
                monsterHealth = 0;
            }
            System.out.println(
                    "Monster: " + monster.getName() + " HP: " + monster.getHp() + " vs "
                            + player.getName() + " HP: " + player.getCurrentHp()
            );

            if (monsterHealth > 0) {
                monster.attack(player);
            }
            // delay 1000ms
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                // Hantera eventuellt avbrott här
                e.printStackTrace();
            }
            // Loop until either player or monster is dead
        }

        if (player.getCurrentHp() > 0) {
            victoryEarnings(player, monster.getXpReward(), monster.getGoldReward());
        } else {
            System.out.println("You lost the fight and died!");
        }
    }

    private void victoryEarnings(Player player, int xpReward, int goldReward) {
        System.out.println("You won the fight!");
        player.increaseXP(xpReward);
        player.levelUp(this);
        player.addGold(goldReward);
        System.out.println("You have " + player.getCurrentHp() + " HP left and earned " + goldReward + " gold!");
        System.out.println("You have " + player.getXp() + " XP and are at level " + player.getLevel() + "!");
    }

    private void findTreasureWithoutMonster(Player player) {
        System.out.println("You found a treasure chest!");
        int goldAmount = getRandomValurFromTwentyToOneHundred();
        System.out.println("You found " + goldAmount + " gold!");
        player.addGold(goldAmount);
    }

    private int getRandomValurFromTwentyToOneHundred() {
        return new Random().nextInt(81) + 20;
    }

    private Monster createMonster() {
        // Create 5 monsters and return one of them
        Monster[] monsters = new Monster[5];
        monsters[0] = new Monster("Goblin", 20, 5, 20, 20);
        monsters[1] = new Monster("Orc", 25, 8, 30, 30);
        monsters[2] = new Monster("Troll", 35, 11, 40, 40);
        monsters[3] = new Monster("Baby Giant", 40, 14, 50, 50);
        monsters[4] = new Monster("Baby Dragon", 45, 17, 60, 60);

        int randomIndex = getRandomIndex(monsters);
        return monsters[randomIndex];
    }

    private Boss createBoss() {
        // Create 3 Bosses and return one of them
        Boss[] bosses = new Boss[3];
        bosses[0] = new Boss("Giant Dragon", 50, 20, 60, 70);
        bosses[1] = new Boss("Giant Troll", 60, 25, 70, 80);
        bosses[2] = new Boss("Giant Giant", 70, 30, 80, 90);

        int randomIndex = getRandomIndex(bosses);
        return bosses[randomIndex];
    }

    private int getRandomIndex(Monster[] monsters) {
        return new Random().nextInt(monsters.length);
    }
}
