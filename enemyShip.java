public class enemyShip{
	public int health = 0;
	private int shield = 0;
	private int count = 1;
	private String[] slots = new String[5];
	public Weapon weapons = new Weapon();
	private String[] spaceshipImage = {
"          ▒▒▒▒▒▒▒▒▒▒▒▒▒▒                           \n    ░░░░▒▒▓▓          ▒▒▒▒▒▒▒▒▒▒                   \n  ░░▒▒▒▒▓▓▓▓                  ▓▓▓▓▓▓▓▓             \n    ░░▒▒▓▓▓▓                        ▒▒▒▒▒▒         \n          ▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒     \n\n", 
"          ▒▒▒▒▒▒▒▒▒▒▒▒▒▒                  ░░░░     \n        ░░▓▓          ▒▒▒▒▒▒▒▒▒▒        ░░▒▒▒▒░░   \n    ░░▒▒▓▓▓▓                  ▓▓▓▓▓▓▓▓░░▒▒▓▓▓▓▒▒░░ \n      ░░▒▒▓▓                        ▒▒▒▒▓▓▓▓▒▒░░   \n          ▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒     \n\n",
"          ▒▒▒░░░░░░░░░░░░                          \n        ░░▓▓          ░░░░░░░░░░░░                 \n        ░░▓▓                  ▓▓▓▓▓▓▓▓             \n        ░░▓▓                        ░░░░░░         \n          ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░    \n\n"
	};
	public enemyShip(){ 
		slots[0] = "Rocket";
	}

	public void printShipDate(){
		System.out.println("Health: "+ health + " Shield: "+shield);
		weapons.stateWeaponStats();
	}
	public void unpdateWeaponsBay(){
		weapons.setWeaponSlots(slots);
	}

	public void setStats(int health, int shield, String[] slots){
		this.health = health;
		this.shield = shield;
		this.slots = slots;
	}

	public void takeDamage(int damage){
		if(shield > 0){
			shield -= damage;
		}
		else{
			health -= damage;
		}
	}
}