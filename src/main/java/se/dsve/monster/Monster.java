package se.dsve.monster;

import se.dsve.combat.Combatant;

public class Monster implements Combatant {
    private String name;
    private int hp;
    private int damage;
    private int goldReward;
    private int xpReward;

    public Monster(String name, int hp, int damage, int goldReward, int xpReward) {
        if (goldReward < 0 || xpReward < 0 || hp < 0 || damage < 0) {
            throw new IllegalArgumentException();
        }

        this.name = name;
        this.hp = hp;
        this.damage = damage;
        this.goldReward = goldReward;
        this.xpReward = xpReward;
    }

    @Override
    public void takeDamage(int damage) {
        this.hp -= damage;
        if (this.hp <= 0) {
            this.hp = 0;
        }
    }

    @Override
    public int attack() {
        return this.damage;
    };

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public int getDamage() {
        return damage;
    }

    public int getGoldReward() {
        return goldReward;
    }

    public void setGoldReward(int goldReward) {
        this.goldReward = goldReward;
    }

    public int getXpReward() {
        return xpReward;
    }

    public void setXpReward(int xpReward) {
        this.xpReward = xpReward;
    }
}
