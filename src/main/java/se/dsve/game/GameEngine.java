package se.dsve.game;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import se.dsve.character.Player;
import se.dsve.combat.CombatResult;
import se.dsve.combat.CombatService;
import se.dsve.factory.MonsterFactory;
import se.dsve.monster.Boss;
import se.dsve.monster.Monster;
import se.dsve.utils.InputHandler;

import java.util.Random;

public class GameEngine {
    private static final Logger logger = LoggerFactory.getLogger(GameEngine.class);
    private int startHP = 100;
    private int levelXp = 50;
    private int weaponDamage = 10;
    private boolean isGameStarted = false;
    private final CombatService combatService = new CombatService();
    private final MonsterFactory monsterFactory = new MonsterFactory();
    private static final double MONSTER_ENCOUNTER_CHANSE = 0.9;
    private static final double BOSS_ENCOUNTER_CHANSE = 0.1;
    private static final double LOOT_CHANCE = 0.1;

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
        logger.info("Game started!");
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

    public void increaseLevelXp() {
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
        return new Random().nextDouble() < MONSTER_ENCOUNTER_CHANSE;
    }

    private boolean meetBoss() {
        /* 10% chance of meeting a Boss */
        return new Random().nextDouble() < BOSS_ENCOUNTER_CHANSE;
    }

    private void fight(Player player) {
        Monster enemy = meetBoss() ? createBoss() : createMonster();
        logger.info("A " + (enemy instanceof Boss ? "Boss" : "Monster") + " appeares!");

        CombatResult result = combatService.fight(player, enemy);

        if (result == CombatResult.PLAYER_WIN) {
            victoryEarnings(player, enemy.getXpReward(), enemy.getGoldReward());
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
        return monsterFactory.createMonster();
    }

    private Boss createBoss() {
        return monsterFactory.createBoss();
    }
}
