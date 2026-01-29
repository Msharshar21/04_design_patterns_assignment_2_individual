package se.dsve.monster;

import se.dsve.character.Player;

import java.util.Random;

public class Boss extends Monster {
    public Boss(String name, int hp, int damage, int goldReward, int xpReward) {
        super(name, hp, damage, goldReward, xpReward);
        if (getRandomValueFromZeroToOneHundred() > 50) {
            multiplyRewards();
        }
    }

    public void specialAttack(Player player) {
        int value = getRandomValueFromZeroToOneHundred();
        int dealtDamage = this.getDamage();
        dealtDamage = getDamageMultiplier(player, dealtDamage);

        if (value < 31) {
            System.out.println(getName() + " used special attack!");
            dealtDamage = (int) (dealtDamage * 1.5);
        } else {
            System.out.println(getName() + " did not use special attack!");
        }
        player.damageTaken(dealtDamage);
        System.out.println(player.getName() + " took " + dealtDamage + " damage!");
    }

    public void specialDefence(Player player) {
        int value = getRandomValueFromZeroToOneHundred();
        int damage = player.getWeapon().getDamage();
        if (value < 31) {
            System.out.println(getName() + " used special defence!");
            damage = (int) (player.getWeapon().getDamage() * 0.5);
        } else {
            System.out.println(getName() + " did not use special defence!");
        }
        this.damageTaken(player.getName(), damage);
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
