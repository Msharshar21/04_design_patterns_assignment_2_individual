package se.dsve.factory;

import se.dsve.monster.Boss;
import se.dsve.monster.Monster;
import java.util.List;
import java.util.Random;

public class MonsterFactory {
    private final Random random = new Random();

    private final List<MonsterTemplate> monsterTemplates = List.of(
            new MonsterTemplate("Goblin", 20, 5, 20, 20),
            new MonsterTemplate("Orc", 25, 8, 30, 30),
            new MonsterTemplate("Troll", 35, 11, 40, 40),
            new MonsterTemplate("Baby Giant", 40, 14, 50, 50),
            new MonsterTemplate("Baby Dragon", 45, 17, 60, 60)
    );

    private final List<MonsterTemplate> bossTemplates = List.of(
            new MonsterTemplate("Giant Dragon", 50, 20, 60, 70),
            new MonsterTemplate("Giant Troll", 60, 25, 70, 80),
            new MonsterTemplate("Giant Giant", 70, 30, 80, 90)
    );

    public Monster createMonster() {
        MonsterTemplate template = monsterTemplates.get(random.nextInt(monsterTemplates.size()));
        return new Monster(template.name, template.hp, template.damage,
                template.goldReward, template.xpReward);
    }

    public Boss createBoss() {
        MonsterTemplate template = bossTemplates.get(random.nextInt(bossTemplates.size()));
        return new Boss(template.name, template.hp, template.damage,
                template.goldReward, template.xpReward);
    }

    private record MonsterTemplate(String name, int hp, int damage, int goldReward, int xpReward) {}
}
