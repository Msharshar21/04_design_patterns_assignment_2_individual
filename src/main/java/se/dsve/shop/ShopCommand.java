package se.dsve.shop;

import se.dsve.character.Player;

public interface ShopCommand {
    void execute(Player player);

    boolean canExecute(Player player);

    int getCost();

    String getDescription();
}
