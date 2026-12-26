import java.util.Arrays;

public class Weapon {
    private String[] weapons = {
        "Rocket"
    };

    private String[] weaponSlots = new String[5];
    private int turn = 0;

    public Weapon() {
    }

    public void stateWeaponStats() {
        for (String weapon : weaponSlots) {
            System.out.print(weapon);
            if ("Rocket".equals(weapon)) {
                System.out.println(" | Does 3-5 damage | Attack Cooldown 1 turn");
            } else {
                System.out.println();
            }
        }
    }

    public int damage() {
        int damage = 0;
        for (String weapon : weaponSlots) {
            if ("Rocket".equals(weapon)) {
                if (turn % 1 == 0) {
                    damage += (int) (Math.random() * 3) + 3;
                }
            }
            if("".equals(weapon)){
            	System.out.println("Empty");
            }
        }
        return damage; 
    }
 
    public void nextTurn() {
        turn++;
    }

    public void restartTurnCounter() {
        turn = 0;
    }

    public void setWeaponSlots(String[] slots) {
        Arrays.fill(weaponSlots, null);
        if (slots == null) {
            return;
        }

        int limit = Math.min(weaponSlots.length, slots.length);
        for (int s = 0; s < limit; s++) {
            weaponSlots[s] = slots[s];
        }
    }
}
