package se.dsve.game;

/**
 * Interface for listeners to game events.
 */
public interface GameEventListener {
    /**
     * Method called when a game event occurs.
     * 
     * @param event The event type.
     * @param data  Optional data associated with the event (e.g., amount of gold,
     *              player instance).
     */
    void onEvent(GameEvent event, Object data);
}
