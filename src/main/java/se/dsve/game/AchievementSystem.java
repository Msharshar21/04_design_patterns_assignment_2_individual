package se.dsve.game;

import java.util.HashSet;
import java.util.Set;

public class AchievementSystem implements GameEventListener {
    private final Set<String> achievements = new HashSet<>();

    @Override
    public void onEvent(GameEvent event, Object data) {
        switch (event) {
            case LEVEL_UP -> {
                if ((Integer) data >= 5)
                    unlock("Halfway Hero (Reached Level 5)");
                if ((Integer) data >= 10)
                    unlock("Legendary Warrior (Reached Level 10)");
            }
            case GOLD_EARNED -> {
                if ((Integer) data >= 100)
                    unlock("Lucky Find (100+ Gold found)");
            }
            case COMBAT_WIN -> unlock("First Victim (Defeated your first monster)");
            case ITEM_PURCHASED -> unlock("Customer of the Month (Bought something in the shop)");
            default -> {
            }
        }
    }

    private void unlock(String name) {
        if (achievements.add(name)) {
            System.out.println("\n[ACHIEVEMENT UNLOCKED] " + name + "\n");
        }
    }
}
