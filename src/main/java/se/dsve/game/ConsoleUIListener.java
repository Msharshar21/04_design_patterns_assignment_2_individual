package se.dsve.game;

import se.dsve.monster.Monster;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConsoleUIListener implements GameEventListener {
    private static final Logger logger = LoggerFactory.getLogger(ConsoleUIListener.class);

    @Override
    public void onEvent(GameEvent event, Object data) {
        switch (event) {
            case GAME_START -> {
                System.out.println("--- Adventure Begins! ---");
                logger.info("Game event: START");
            }
            case GAME_END -> {
                System.out.println("--- Adventure Over ---");
                logger.info("Game event: END");
            }
            case COMBAT_WIN -> {
                Monster monster = (Monster) data;
                System.out.println("Victory! You defeated " + monster.getName() + "!");
                logger.info("Game event: COMBAT_WIN against {}", monster.getName());
            }
            case COMBAT_LOSS -> {
                Monster monster = (Monster) data;
                System.out.println("Defeat! You were bested by " + monster.getName() + ".");
                logger.info("Game event: COMBAT_LOSS against {}", monster.getName());
            }
            case PLAYER_DEATH -> {
                System.out.println("YOU HAVE DIED! Game Over.");
                logger.warn("Game event: PLAYER_DEATH");
            }
            case LEVEL_UP -> {
                Integer level = (Integer) data;
                System.out.println("LEVEL UP! You are now level " + level + "!");
                logger.info("Game event: LEVEL_UP to {}", level);
            }
            case GOLD_EARNED -> {
                Integer gold = (Integer) data;
                System.out.println("You found " + gold + " gold!");
                logger.info("Game event: GOLD_EARNED: {}", gold);
            }
            case TREASURE_FOUND -> {
                System.out.println("You found a treasure chest!");
                logger.info("Game event: TREASURE_FOUND");
            }
            case ITEM_PURCHASED -> {
                String item = (String) data;
                System.out.println("Purchased: " + item);
                logger.info("Game event: ITEM_PURCHASED: {}", item);
            }
        }
    }
}
