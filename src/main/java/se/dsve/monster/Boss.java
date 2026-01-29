package se.dsve.monster;

import se.dsve.character.Player;

import java.util.Random;

public class Boss extends Monster {
    private final Random random = new Random();
    private static final double SPECIAL_ATTACK_CHANCE = 0.3;
    private static final double SPECIAL_ATTACK_MULTIPLIER = 1.5;

    public Boss(String name, int hp, int damage, int goldReward, int xpReward) {
        super(name, hp, damage, goldReward, xpReward);
        if (getRandomValueFromZeroToOneHundred() > 50) {
            multiplyRewards();
        }
    }

    @Override
    public int attack() {
        int baseDamage = super.attack();

        if (random.nextDouble() < SPECIAL_ATTACK_CHANCE) {
            System.out.println(getName() + " used a special attack move!");
            return (int) (baseDamage * SPECIAL_ATTACK_MULTIPLIER);
        }

        System.out.println(getName() + " attacks normally!");
        return baseDamage;
    }

    private void multiplyRewards() {
        int xpReward = (int) (this.getXpReward() * 1.5);
        int goldReward = (int) (this.getGoldReward() * 1.5);
        this.setXpReward(xpReward);
        this.setGoldReward(goldReward);
    }

    private int getRandomValueFromZeroToOneHundred() {
        Random random = new Random();
        return random.nextInt(101);
    }
}
