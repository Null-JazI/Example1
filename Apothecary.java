// I worked on the homework assignment alone, using only course materials.
//Apothecary.java

import java.util.Scanner;
import java.text.DecimalFormat;

public class Apothecary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Name Formatting
        System.out.print("Welcome to my apothecary! Please enter your name here: ");
        String rawName = sc.nextLine().trim();
        String name = rawName.isEmpty()
                ? "Apprentice"
                : Character.toUpperCase(rawName.charAt(0)) + rawName.substring(1).toLowerCase();

        // Ask which potion they want
        System.out.println();
        System.out.print("Hello " + name + ", which potion do you want me to brew? ");
        String potionInput = sc.nextLine();

        // Handle special case
        if (potionInput.equalsIgnoreCase("Death Poison")) {
            System.out.println("GUARDS!");
            sc.close();
            return;
        }

        // Potion Types
        final String POC = "Potion of Clarity";
        final String EOA = "Elixir of Agility";
        final String HD  = "Healing Draught";
        final String EEP = "Elixir of Elemental Power";

        // Ingredient costs
        final int COST_CRYSTAL_DEW = 10;
        final int COST_SWIFT_FEATHER = 20;
        final int COST_PHOENIX_FEATHER = 50;
        final int COST_MOONLIT_DEW = 15;
        final int COST_LAVA_STONE = 30;

        // Potion Selection
        String potion = "";
        if (potionInput.equalsIgnoreCase(POC)) {
            potion = POC;
        } else if (potionInput.equalsIgnoreCase(EOA)) {
            potion = EOA;
        } else if (potionInput.equalsIgnoreCase(HD)) {
            potion = HD;
        } else if (potionInput.equalsIgnoreCase(EEP)) {
            potion = EEP;
        } else {
            System.out.println("I am sorry, I cannot brew that potion.");
            sc.close();
            return;
        }

        // Show recipe and ask for quantity
        String recipeLine;
        switch (potion) {
            case POC:
                recipeLine = "The Potion of Clarity requires 2 Vials of Crystal Dew. How many would you like? ";
                break;
            case EOA:
                recipeLine = "The Elixir of Agility requires 3 Swift Feathers. How many would you like? ";
                break;
            case HD:
                recipeLine = "The Healing Draught requires 1 Phoenix Feather and 2 Vials of Moonlit Dew. How many would you like? ";
                break;
            default: 
                recipeLine = "The Elixir of Elemental Power requires 1 Vial of Moonlit Dew, 3 Lava Stones, and 2 Phoenix Feathers. How many would you like? ";
                break;
        }
        System.out.print(recipeLine);
        String qtyLine = sc.nextLine().trim();

        // Parse amount - default to 1 if invalid
        int amount;
        if (qtyLine.matches("\\d+")) {
            int n = Integer.parseInt(qtyLine);
            amount = (n < 1) ? 1 : n;
        } else {
            amount = 1;
        }

        // Missing Ingredients Logic Cost
        int missingCost = 0;

        if (potion.equals(POC)) {
            System.out.println();
            System.out.print("How many Vials of Crystal Dew will you provide? ");
            int have = Integer.parseInt(sc.nextLine().trim());
            int need = 2 * amount;
            if (have < need) {
                missingCost += (need - have) * COST_CRYSTAL_DEW;
            }
        } else if (potion.equals(EOA)) {
            System.out.print("\n"+"How many Swift Feathers will you provide? ");
            int have = Integer.parseInt(sc.nextLine().trim());
            int need = 3 * amount;
            if (have < need) {
                missingCost += (need - have) * COST_SWIFT_FEATHER;
            }
        } else if (potion.equals(HD)) {
            System.out.print("\n"+"How many Phoenix Feathers will you provide? ");
            int havePF = Integer.parseInt(sc.nextLine().trim());
            int needPF = 1 * amount;
            if (havePF < needPF) {
                missingCost += (needPF - havePF) * COST_PHOENIX_FEATHER;
            }
            System.out.print("How many Vials of Moonlit Dew will you provide? ");
            int haveMD = Integer.parseInt(sc.nextLine().trim());
            int needMD = 2 * amount;
            if (haveMD < needMD) {
                missingCost += (needMD - haveMD) * COST_MOONLIT_DEW;
            }
        } else {
            System.out.println();
            System.out.print("How many Vials of Moonlit Dew will you provide? ");
            int haveMD = Integer.parseInt(sc.nextLine().trim());
            int needMD = 1 * amount;
            if (haveMD < needMD) {
                missingCost += (needMD - haveMD) * COST_MOONLIT_DEW;
            }

            System.out.print("How many Lava Stones will you provide? ");
            int haveLS = Integer.parseInt(sc.nextLine().trim());
            int needLS = 3 * amount;
            if (haveLS < needLS) {
                missingCost += (needLS - haveLS) * COST_LAVA_STONE;
            }

            System.out.print("How many Phoenix Feathers will you provide? ");
            int havePF = Integer.parseInt(sc.nextLine().trim());
            int needPF = 2 * amount;
            if (havePF < needPF) {
                missingCost += (needPF - havePF) * COST_PHOENIX_FEATHER;
            }
        }

        // Order note
        System.out.print("\n"+"Is there anything I should know? ");
        String note = sc.nextLine();

        // Total cost calculation
        boolean advanced = potion.equals(HD) || potion.equals(EEP);
        int serviceFee = advanced ? 20 : 10;
        int perPotion = advanced ? 25 : 15;

        double total = serviceFee + (perPotion * amount) + missingCost;

        if (note.equals("The order is for the King")) {
            total *= 0.5;
        }

        // Potion Plural Formatting
        String pluralKind;
        if (potion.equals(POC)) {
            pluralKind = (amount > 1) ? "Potions" : "Potion";
            potion = pluralKind + " of Clarity";
        } else if (potion.equals(EOA)) {
            pluralKind = (amount > 1) ? "Elixirs" : "Elixir";
            potion = pluralKind + " of Agility";
        } else if (potion.equals(HD)) {
            potion = (amount > 1) ? "Healing Draughts" : "Healing Draught";
        } else {
            pluralKind = (amount > 1) ? "Elixirs" : "Elixir";
            potion = pluralKind + " of Elemental Power";
        }

        // Printing Price
        DecimalFormat money = new DecimalFormat("$0.00");
        System.out.println();
        System.out.println(name + ", thank you for requesting the " + potion + ". The cost is " + money.format(total) + ".");

        sc.close();
    }
}