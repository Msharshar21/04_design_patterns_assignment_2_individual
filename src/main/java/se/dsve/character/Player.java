package se.dsve.character;

import se.dsve.combat.CombatService;
import se.dsve.combat.Combatant;
import se.dsve.game.GameEngine;
import se.dsve.monster.Monster;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Player implements Combatant {
    private String name;
    private int level = 1;
    private int xp = 0;
    private int currentHp;
    private int totalHp;
    private int goldAmount = 0;
    private Weapon weapon;

    private static final Logger logger = LoggerFactory.getLogger(Player.class);
    private static final int LEVEL_HP_INCREASE = 10;

    public Player(String name, int startHP, Weapon weapon) {
        this.name = name;
        this.currentHp = startHP;
        this.totalHp = startHP;
        this.weapon = weapon;
    }

    public void attack(Monster monster) {
        monster.damageTaken(this.name, weapon.getDamage());
    }

    @Override
    public int attack() {
        return weapon.getDamage();
    }

    @Override
    public void takeDamage(int damage) {
        this.currentHp -= damage;
        if (this.currentHp <= 0) {
            this.currentHp = 0;
        }
    }

    @Override
    public int getHp() {
        return currentHp;
    }

    public void damageTaken(int damage) {
        this.currentHp -= damage;
    }

    public void levelUp(GameEngine gameEngine) {
        while (xp >= gameEngine.getLevelXp()) {
            level++;
            xp = xp - gameEngine.getLevelXp();
            totalHp += LEVEL_HP_INCREASE;
            currentHp = totalHp;
            weapon.upgradeWeaponOnLevelUp();
            System.out.println("You leveled up");
            logger.info("Player {} leveled up to level {}", name, level);
            gameEngine.increaseLevelXp();
        }
    }

    public void increaseXP(int xp) {
        this.xp += xp;
    }

    public void upgradeWeaponInShop(int cost) {
        buyItem(cost);
        weapon.upgradeWeaponInShop();
    }

    public void restoreHpInShop(int cost) {
        buyItem(cost);
        restoreHp();
    }

    public void buyItem(int cost) {
        this.goldAmount -= cost;
    }

    public void restoreHp() {
        this.currentHp = this.totalHp;
    }

    public void addGold(int gold) {
        goldAmount += gold;
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int getXp() {
        return xp;
    }

    public void setXp(int xp) {
        this.xp = xp;
    }

    public int getTotalHp() {
        return totalHp;
    }

    public int getCurrentHp() {
        return currentHp;
    }

    public void setCurrentHp(int currentHp) {
        this.currentHp = currentHp;
    }

    public Weapon getWeapon() {
        return weapon;
    }

    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    public int getGoldAmount() {
        return goldAmount;
    }

    public void setGoldAmount(int goldAmount) {
        this.goldAmount = goldAmount;
    }

    public void setTotalHp(int totalHp) {
        this.totalHp = totalHp;
    }
}
