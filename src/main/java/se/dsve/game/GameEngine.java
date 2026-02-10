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

import java.util.ArrayList;
import java.util.List;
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
    private final List<GameEventListener> listeners = new ArrayList<>();
    private static final int MIN_TREASURE_GOLD = 20;
    private static final int MAX_TREASURE_GOLD = 100;

    public void addListener(GameEventListener listener) {
        listeners.add(listener);
    }

    public void notifyListeners(GameEvent event, Object data) {
        for (GameEventListener listener : listeners) {
            listener.onEvent(event, data);
        }
    }

    public void setDifficulty(Difficulty difficulty) {
        if (isGameStarted) {
            System.out.println("Cannot change difficulty while game is running!");
        } else {
            this.startHP = difficulty.getStartHp();
            this.levelXp = difficulty.getLevelXp();
            this.weaponDamage = difficulty.getWeaponDamage();
        }
    }

    public void startGame() {
        isGameStarted = true;
        logger.info("Game started!");
        notifyListeners(GameEvent.GAME_START, null);
    }

    public void endGame() {
        isGameStarted = false;
        notifyListeners(GameEvent.GAME_END, null);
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
                case 1 -> visitLocation(player, Location.FORREST);
                case 2 -> visitLocation(player, Location.CAVE);
                case 3 -> visitLocation(player, Location.CASTLE);
                case 4 -> visitLocation(player, Location.HELL);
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
            if (player.getCurrentHp() <= 0) {
                endGame();
                System.out.println("You have died! You lose!");
            }
        }
    }

    public void visitLocation(Player player, Location location) {
        System.out.println(location.getDescription());
        startAdventure(player);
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
            victoryEarnings(player, enemy);
        } else {
            notifyListeners(GameEvent.COMBAT_LOSS, enemy);
            notifyListeners(GameEvent.PLAYER_DEATH, player);
        }
    }

    private void victoryEarnings(Player player, Monster enemy) {
        notifyListeners(GameEvent.COMBAT_WIN, enemy);
        player.increaseXP(enemy.getXpReward());
        player.levelUp(this);
        player.addGold(enemy.getGoldReward());
        notifyListeners(GameEvent.GOLD_EARNED, enemy.getGoldReward());
    }

    private void findTreasureWithoutMonster(Player player) {
        notifyListeners(GameEvent.TREASURE_FOUND, null);
        int goldAmount = getRandomValurFromTwentyToOneHundred();
        player.addGold(goldAmount);
        notifyListeners(GameEvent.GOLD_EARNED, goldAmount);
    }

    private int getRandomValurFromTwentyToOneHundred() {
        return new Random().nextInt(MAX_TREASURE_GOLD - MIN_TREASURE_GOLD + 1) + MIN_TREASURE_GOLD;
    }

    private Monster createMonster() {
        return monsterFactory.createMonster();
    }

    private Boss createBoss() {
        return monsterFactory.createBoss();
    }
}
