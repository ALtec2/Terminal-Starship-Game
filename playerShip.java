import java.util.Arrays;
public class playerShip{
	private int health = 100;
	private int shield = 50;
	private int count = 1;
	private String[] slots = new String[5];
	public Weapon weapons = new Weapon();
	private String[] spaceshipImage = {
"          ▒▒▒▒▒▒▒▒▒▒▒▒▒▒                           |\n    ░░░░▒▒▓▓          ▒▒▒▒▒▒▒▒▒▒                   |\n  ░░▒▒▒▒▓▓▓▓                  ▓▓▓▓▓▓▓▓             |\n    ░░▒▒▓▓▓▓                        ▒▒▒▒▒▒         |\n          ▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒     |\n\n", 
"          ▒▒▒▒▒▒▒▒▒▒▒▒▒▒                  ░░░░     |\n        ░░▓▓          ▒▒▒▒▒▒▒▒▒▒        ░░▒▒▒▒░░   |\n    ░░▒▒▓▓▓▓                  ▓▓▓▓▓▓▓▓░░▒▒▓▓▓▓▒▒░░ |\n      ░░▒▒▓▓                        ▒▒▒▒▓▓▓▓▒▒░░   |\n          ▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒     |\n\n",
"          ▒▒▒░░░░░░░░░░░░                          |\n        ░░▓▓          ░░░░░░░░░░░░                 |\n        ░░▓▓                  ▓▓▓▓▓▓▓▓             |\n        ░░▓▓                        ░░░░░░         |\n          ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░    |\n\n"
	};
	public playerShip(){ 
		slots[0] = "rocket";
		weapons.setWeaponSlots(slots);
	}

	public void printShipData(){
		if(health > 50){
			System.out.println(spaceshipImage[0]);
		}
		else if(health > 10){
			System.out.println(spaceshipImage[1]);
		}
		else{
			System.out.println(spaceshipImage[2]);
		}
		System.out.println("Health: "+ health + " Shield: "+shield);
		weapons.stateWeaponStats();

	}
	public void unpdateWeaponsBay(){
		weapons.setWeaponSlots(slots);
	}

	public void fight(enemyShip enemy){
		weapons.restartTurnCounter();
		enemy.weapons.restartTurnCounter();
		while(health > 0 && enemy.health > 0){
			enemy.takeDamage(weapons.damage());
			takeDamage(enemy.weapons.damage());
			//
			//enemy.printShipData();
		}
		printShipData();
		if(getHealth()<0){
    		System.out.println("Died to a rando");
    	}
		shield+= 5;
		
	}
	public void takeDamage(int damage){
		if(shield > 0){
			shield -= damage;
		}
		else{
			health -= damage;
		}
	}
	public void addHealth(int health){
		this.health+=health;
	}
	public void addShield(int health){
		this.shield+=shield;
	}

	public void setWeaponSlots(String[] newSlots) {
        slots = Arrays.copyOf(newSlots, slots.length);
        weapons.setWeaponSlots(slots);
    }
    public int getHealth() {
    	return health;
    }
    public void getFreeGun(){
        weapons.getFreeGun();
    }


}
