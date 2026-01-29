package se.dsve.combat;

public interface Combatant {
    String getName();
    int getHp();
    void takeDamage(int damage);
    int attack();
}
