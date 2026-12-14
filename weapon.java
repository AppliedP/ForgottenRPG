public class weapon {
    String name;
    int damage;
    int reach;

    public void assignDmg(String weaponName) {
        name = weaponName;

        switch (weaponName) {
            case "Greataxe" -> {
                damage = 12;
                reach = 10;
            }
            case "Longsword" -> {
                damage = 8;
                reach = 5;
            }
            case "Dagger" -> {
                damage = 2;
                reach = 5;
            }
            case "Halberd" -> {
                damage = 10;
                reach = 10;
            }
            case "Shortsword" -> {
                damage = 4;
                reach = 5;
            }
            case "Bow" -> {
                damage = 6;
                reach = 60;
            }
            case "Throwing Dagger" -> {
                damage = 2;
                reach = 30;
            }
            case "Handaxe" -> {
                damage = 7;
                reach = 5;
            }
            case "Staff" -> {
                damage = 6;
                reach = 5;
            }
            default -> {
                throw new IllegalArgumentException(
                    "Unknown weapon: " + weaponName
                );
            }
        }
    }
}