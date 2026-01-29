package se.dsve.combat;

import se.dsve.common.Damageable;
import se.dsve.common.Nameable;

public interface Combatant extends Nameable, Damageable, Attacker {
    String getName();
    int getHp();
    void takeDamage(int damage);
    int attack();
}
