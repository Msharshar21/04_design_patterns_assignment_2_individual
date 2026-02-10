package se.dsve.shop;

import se.dsve.character.Player;
import se.dsve.utils.InputHandler;
import java.util.ArrayList;
import java.util.List;

public class Shop {
    private final List<ShopCommand> commands;

    public Shop() {
        this.commands = new ArrayList<>();
        this.commands.add(new UpgradeWeaponCommand(75));
        this.commands.add(new RestoreHealthCommand(100));
        this.commands.add(new BuyFireEnchantmentCommand(150));
        this.commands.add(new BuyArmorCommand(120, 2));
    }

    public void addCommand(ShopCommand command) {
        commands.add(command);
    }

    private void ui(Player player) {
        System.out.println("=== The Shopper ===");
        System.out.println(player.getName() + " has: " + player.getGoldAmount() + " gold.");
        System.out.println();
        for (int i = 0; i < commands.size(); i++) {
            ShopCommand cmd = commands.get(i);
            System.out.println("[" + (i + 1) + "] - " + cmd.getDescription() + " | -" + cmd.getCost() + " gold");
        }
        System.out.println();
        System.out.println("[0] - Return to main menu");
    }

    public void menu(Player player) {
        int choice = -1;
        while (choice != 0) {
            ui(player);
            choice = InputHandler.getInt(0, commands.size());
            if (choice > 0 && choice <= commands.size()) {
                ShopCommand command = commands.get(choice - 1);
                if (command.canExecute(player)) {
                    command.execute(player);
                    System.out.println("Action successful: " + command.getDescription());
                } else {
                    System.out.println("Cannot perform action! Check your gold amount.");
                }
            } else if (choice == 0) {
                System.out.println("Returning to main menu...");
            } else {
                System.out.println("Wrong input!");
            }
        }
    }
}
