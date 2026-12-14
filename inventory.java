public class inventory {
    String[] weapons;
    String[] items;
    String[] accessories;

    public void assignItems(player player) {
        switch (player.clas) {
            case "Barbarian" -> {
                weapons = new String[] {"Greataxe", "Handaxe"};
                items = new String[] {"Rage Shrooms", "Wound Packer"};
            }
            case "Fighter" -> {
                weapons = new String[] {"Longsword", "Dagger"};
                items = new String[] {"Whetsone", "Rations"};
            }
            case "Mage" -> {
                weapons = new String[] {"Staff"};
                items = new String[] {"Tome Book", "Casting Components"};
            }
            case "Paladin" -> {
                weapons = new String[] {"Halberd", "Shortsword"};
                items = new String[] {"Prayer Roper", "Holy Book"};
            }
            case "Rogue" -> {
                weapons = new String[] {"Bow", "Dagger", "Throwing Dagger"};
                items = new String[] {"Cloak", "Disguise Kit"};
            }
        }

    }
    public void displayInventory(player player1) {
        System.out.printf("""
        ===========================
        Weapons:\n""");
            for (int i = 0; i < weapons.length; i++) {
                System.out.printf(" %d. %s\n", i + 1, weapons[i]);
            }

        System.out.printf("""
        ===========================
        Items:\n""");

            for (int a = 0; a < items.length; a++) {
                System.out.printf(" %d. %s\n", a + 1, items[a]);
            }
        
        System.out.printf("===========================\n");
    }

}