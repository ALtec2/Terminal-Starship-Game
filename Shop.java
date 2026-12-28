import java.util.Arrays;
import java.util.Scanner;

public class Shop {
    private static final String[] WEAPONS = {
        "rocket(3)",
        "lance_rocket(6)",
        "accelerator(6)",
        "Empty",
        "Repair Ship(20-30 hp)",
        "Remove Weapon"
    };

    private String[] weaponStocks = new String[3];
    private String[] otherStocks = new String[2];
    private String[] boughtItems = new String[5];
    private Scanner scanner = new Scanner(System.in);
    private String[] shipSlot = new String[5];
    private int count = 0;
    private int coin = 0;

    public Shop() {
    }

    public String[] openShop(int coin) {
        this.coin = coin;
        stockShop();
        otherStocks[0] = WEAPONS[4];
        otherStocks[1] = WEAPONS[5];
        int choice = 0;

        while (choice != 5 && choice != 6) {
            print();
            choice = scanner.nextInt();

            if (choice == 0) {
                if (count < boughtItems.length) {
                    if(coin< 3){
                        System.out.println("YOU POOOOOOOR");
                    }
                    else{
                        boughtItems[count] = "Repair";
                        otherStocks[0] = WEAPONS[3];
                        coin-=3;
                        count++;
                    }    
                }
                else {
                    System.out.println("Bought items list is full");
                }
            } 
            else if (choice == 1) {
                detachWeapon();
                otherStocks[1] = WEAPONS[3];
                coin-=3;
            } 
            else if (choice >= 2 && choice <= 4) {
                int stockIndex = choice - 2;
                if (count < shipSlot.length) {
                    if(weaponStocks[stockIndex].equals("rocket(3)")){
                        if(coin< 3){
                            System.out.println("You can't afford");
                        }
                        else{
                            shipSlot[count] = weaponStocks[stockIndex];
                            otherStocks[0] = WEAPONS[3];
                            coin-=3;
                            count++;
                            weaponStocks[stockIndex] = WEAPONS[3];
                        }
                    }
                    else{
                        if(coin< 6){
                            System.out.println("You can't afford");
                        }
                        else{
                            shipSlot[count] = weaponStocks[stockIndex];
                            otherStocks[0] = WEAPONS[3];
                            coin-=6;
                            count++;
                            weaponStocks[stockIndex] = WEAPONS[3];
                        }
                    }
                } 
                else {
                    System.out.println("All Slots are full");
                }
            }
            else if (choice == 5) {
                System.out.println("Leaving Shop");
            } 
            else {
                System.out.println("Invalid option");
            }
        }

        return Arrays.copyOf(boughtItems, count);
    }

    public void stockShop() {
        for (int x = 0; x < weaponStocks.length; x++) {
            weaponStocks[x] = WEAPONS[(int) (Math.random() * 3)];
        }
    }

    public void detachWeapon() {
        System.out.println("Detaching Weapons (Pick index to Detach)");
        for (int n = 0; n < shipSlot.length; n++) {
            System.out.println(shipSlot[n] + " (" + n + ")");
        }
        int slotIndex = scanner.nextInt();
        if (slotIndex >= 0 && slotIndex < shipSlot.length) {
            shipSlot[slotIndex] = null;
            compactSlots();
        } else {
            System.out.println("Invalid slot index");
        }
    }

    private void compactSlots() {
        String[] compacted = new String[shipSlot.length];
        int idx = 0;
        for (String item : shipSlot) {
            if (item != null) {
                compacted[idx++] = item;
            }
        }
        shipSlot = compacted;
        count = idx;
    }

    public void print() {
        System.out.println("Shop");
        System.out.println("You have " + coin + " Coins");
        System.out.println(otherStocks[0] + "(0)");
        System.out.println(otherStocks[1] + "(1)");
        System.out.println("________________________\n\nWeapons\n");
        int optionNumber = 2;
        for (String s : weaponStocks){
            System.out.println(s + " (" + optionNumber + ")");
            optionNumber++;
        }
        System.out.println("________________________");
        System.out.println("Leave Shop(5)");
    }

    public void importShipSlots(String[] slot) {
        Arrays.fill(shipSlot, null);
        if (slot != null) {
            int limit = Math.min(shipSlot.length, slot.length);
            for (int i = 0; i < limit; i++) {
                shipSlot[i] = slot[i];
            }
        }
        compactSlots();
    }
    public String[] exportShipSlots(){
        return shipSlot;
    }
    
}
