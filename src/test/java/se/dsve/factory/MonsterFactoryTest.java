package se.dsve.factory;

import org.junit.jupiter.api.Test;
import se.dsve.monster.Boss;
import se.dsve.monster.Monster;

import static org.junit.jupiter.api.Assertions.*;

public class MonsterFactoryTest {
    private final MonsterFactory monsterFactory = new MonsterFactory();

    @Test
    void createMonster_shouldReturnValidMonster() {
        Monster monster = monsterFactory.createMonster();

        assertNotNull(monster);
        assertNotNull(monster.getName());
        assertTrue(monster.getHp() > 0);
        assertTrue(monster.getDamage() > 0);
    }

    @Test
    void createBoss_shouldReturnValidMonster() {
        Boss boss = monsterFactory.createBoss();

        assertNotNull(boss);
        assertTrue(boss instanceof Boss);
        assertTrue(boss.getHp() > 0);
    }
}
