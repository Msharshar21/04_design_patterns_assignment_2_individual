package se.dsve.game;

/**
 * Enumeration of possible game events for the Observer pattern.
 */
public enum GameEvent {
    GAME_START,
    GAME_END,
    LEVEL_UP,
    COMBAT_WIN,
    COMBAT_LOSS,
    PLAYER_DEATH,
    GOLD_EARNED,
    ITEM_PURCHASED,
    TREASURE_FOUND
}
