import java.util.Arrays;

public class Weapon {
    private String[] weapons = {
        "rocket",
        "lance_rocket",
        "accelerator",
        "free_gun",
        "Empty"
    };

    private String[] weaponSlots = new String[5];
    private int turn = 0;

    public Weapon() {
    }
    public void getFreeGun(){
        weaponSlots[0] = "free_gun";
    }

    public void stateWeaponStats() {
        for (String weapon : weaponSlots) {
            System.out.print(weapon);
            if ("rocket".equals(weapon)) {
                System.out.println(" | Does 3-5 damage | Attack Cooldown 1 turn");
            } 
            else if("lance_rocket".equals(weapon)){
                System.out.println(" | Does 20-30 damage | Attack Cooldown 5 turn");
            }
            else if("accelerator".equals(weapon)){
                System.out.println(" | Does turn damage | Attack Cooldown 1 turns");
            }
            else if("free_gun".equals(weapon)){
                System.out.println(" | inf damage | Attack Cooldown 5 turns");
            }
            else {
                System.out.println();
            }
        }
    }

    public int damage() {
        int damage = 0;
        for (String weapon : weaponSlots) {
            if ("rocket".equals(weapon)) {
                if (turn % 1 == 0) {
                    damage += (int) (Math.random() * 3) + 3;
                }
            }
            else if("lance_rocket".equals(weapon)){
            	if (turn % 5 == 0) {
                    damage += (int) (Math.random() * 10) + 20;
                }
            }
            else if("accelerator".equals(weapon)){
                if (turn % 1 == 0) {
                    damage += (int) (Math.random() * turn) + turn;
                }
            }
            else if("free_gun".equals(weapon)){
                if (turn / 5 == 1 && turn != 0) {
                    damage = Integer.MAX_VALUE;
                }
                if(Math.random()<.1){
                    damage += 1;
                }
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
    if (slots == null) {
        Arrays.fill(weaponSlots, null);
        return;
    }

    weaponSlots = Arrays.copyOf(slots, weaponSlots.length);

    for (int i = 0; i < weaponSlots.length; i++) {
        String current = weaponSlots[i];
        if (current == null) {
            continue;
        }

        String cleaned = current.replaceAll(" ", "");
        int parenIndex = cleaned.indexOf("(");
        if (parenIndex != -1) {
            cleaned = cleaned.substring(0, parenIndex);
        }
        weaponSlots[i] = cleaned;
    }
}

    public String[] getWeapons(){
        return weaponSlots;   
    }

}
