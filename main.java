import java.util.Scanner;

public class main {
    public static void main(String []args) {

        player player1 = new player();
        inventory inventory1 = new inventory();

        Scanner keyboard = new Scanner(System.in);
        boolean running = false;
        boolean selecting = true;
        boolean selectingN = true;
        boolean selectingC = true;


        while (selectingN) {
         System.out.printf("Welcome to the world of Valeoria, what is your name?");
         player1.name = keyboard.nextLine();
         System.out.printf("Your name is %s, is this correct?", player1.name);
         String respA = keyboard.nextLine();

            if (respA.equalsIgnoreCase("yes")) {
            selectingN = false;
            }
        
            else if (respA.equalsIgnoreCase("no")) {
            System.out.printf("Let's try again\n");
            }
        }

        while (selectingC) {
         System.out.printf("""
         Welcome %s, what would you like your class to be?
         ------------------------------------------------------
         1. Barbarian
         2. Mage
         3. Fighter
         4. Paladin
         5. Rogue
         """, player1.name);
        int clasChoice = keyboard.nextInt();
        keyboard.nextLine();
            switch (clasChoice) {
                case 1: player1.clas = "Barbarian";
                break;
                case 2: player1.clas = "Mage";
                break;
                case 3: player1.clas = "Fighter";
                break;
                case 4: player1.clas = "Paladin";
                break;
                case 5: player1.clas = "Rogue";
                break;
            }
        System.out.printf("You have selected %s as your class, is this correct?\n", player1.clas);
        String respB = keyboard.nextLine();

            if (respB.equalsIgnoreCase("yes")) {
                selectingC = false;
                player1.assignStats();
                inventory1.assignItems(player1);
            }

            else if (respB.equalsIgnoreCase("no")) {
                System.out.printf("Alright, let's try again.\n");
            }


        }

        System.out.printf("Your stats are as follows:\n");
        player1.displayStats();
        System.out.printf("%s has the following items:\n", player1.clas);
        inventory1.displayInventory(player1);

        // Create a weapon object for each weapon in the inventory
        weapon[] weaponStats = new weapon[inventory1.weapons.length];

        for (int i = 0; i < weaponStats.length; i++) {
            weaponStats[i] = new weapon();
            weaponStats[i].assignDmg(inventory1.weapons[i]);
        }


        enemy enemy1 = new enemy();
        enemy1.enemyType(player1.level);


        combat combat1 = new combat();

    while (player1.health > 0) {


    enemy1.enemyType(player1.level);

    combat1.startCombat(player1, enemy1, weaponStats, keyboard);

    if (player1.health <= 0) {
        System.out.println("Game over!");
        break;
    }

    System.out.println("Fight another enemy? (yes/no)");
    String again = keyboard.next();

    if (!again.equalsIgnoreCase("yes")) {
        break;
    }
}
    }
}
    