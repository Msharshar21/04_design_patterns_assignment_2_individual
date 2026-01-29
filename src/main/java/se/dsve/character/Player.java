package se.dsve.character;

import se.dsve.game.GameEngine;
import se.dsve.monster.Boss;
import se.dsve.monster.Monster;

import java.util.HashMap;

public class Player {
    private String name;
    private int level = 1;
    private int xp = 0;
    private int currentHp;
    private int totalHp;
    private int goldAmount = 0;
    private Weapon weapon;
    HashMap<String, Integer> monsterEncounters = new HashMap<String, Integer>();

    public Player(String name, int startHP, Weapon weapon) {
        this.name = name;
        this.currentHp = startHP;
        this.totalHp = startHP;
        this.weapon = weapon;
    }

    public void attack(Monster monster) {
        monster.damageTaken(this.name, weapon.getDamage());
    }

    public void attackBoss(Boss boss) {
        // TODO: verifiera att det funkar korrekt
//        boss.specialAttack(this);
        boss.specialDefence(this);
    }

    public void damageTaken(int damage) {
        this.currentHp -= damage;
    }

    public void levelUp(GameEngine gameEngine) {
        while (xp >= gameEngine.getLevelXp()){
            level++;
            xp = xp - gameEngine.getLevelXp();
            totalHp += 10;
            currentHp = totalHp;
            weapon.upgradeWeaponOnLevelUp();
            System.out.println("You leveled up");
            gameEngine.increaseLevelXp(this);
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

    public void setName(String name) {
        this.name = name;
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

    public HashMap<String, Integer> getMonsterEncounters() {
        return monsterEncounters;
    }

    public void setMonsterEncounters(HashMap<String, Integer> monsterEncounters) {
        this.monsterEncounters = monsterEncounters;
    }

    public void setTotalHp(int totalHp) {
        this.totalHp = totalHp;
    }
}
