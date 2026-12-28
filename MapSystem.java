import java.util.Scanner;
public class MapSystem{
	private int shipLocation = 1;
	private int amount = 0;
	private String[][]map = new String[13][3];
	private double difficultyMultiplier = Math.random()+1;
	private int coin = 0;
	private Shop shop = new Shop();
	private String[] events = {
		"Starter Worlds",//40%
		"  Hive Worlds ",//25%
		" Astroid Belts",//25%
		" Trader Ship  ",//10%
		"              ",//Empty
		"     Ship     " //Ship's Current Location
	};
	private enemyShip enemy = new enemyShip();
	private playerShip player = new playerShip();
	private Scanner scanner = new Scanner(System.in);
	private int input2 = 0;


	public MapSystem(){
		player.printShipData();
		map[0][0] = events[4];
		map[0][1] = events[5];
		map[0][2] = events[4];
		shipLocation = 1;
		generateMap();
	}

	private void generateMap(){
		double random;
		for(int x = 1; x < map.length; x++){
			for(int y = 0; y < map[x].length; y++){
				random = Math.random();
				if(random < .4){
					map[x][y]= events[0];
				}
				else if(random < .65){
					map[x][y]= events[1];
				}
				else if(random < .9){
					map[x][y]= events[2];
				}
				else{
					map[x][y]= events[3];
				}
			}
		}
	}

	public void print(){
		for(String[] s: map){
			for(String m: s){
				System.out.print("| "+ m + " |");
			}
			System.out.println();
		} 
	}

	public void updateMap(int shipNewLocation) {
	    amount++;
	    if (amount >= map.length) {
	        return;
	    }

	    String currentCell = map[amount][shipNewLocation];

	    if ("Starter Worlds".equals(currentCell)) {
	        enemy.setStats(15, 5, new String[]{"rocket"});
	        enemy.unpdateWeaponsBay();
	        player.fight(enemy);
	        coin += 4;
	        coin = (int) Math.round(coin * 1.05);
	    } 
	    else if ("  Hive Worlds ".equals(currentCell)) {
	        enemy.setStats(50, 15, new String[]{"rocket", "lance_rocket", "accelerator"});
	        enemy.unpdateWeaponsBay();
	        player.fight(enemy);
	        coin += 12;
	        coin = (int) Math.round(coin * 1.2);
	    } 
	    else if (" Trader Ship  ".equals(currentCell)) {
	        shop.importShipSlots(player.weapons.getWeapons());
	        String[] purchased = shop.openShop(coin);
	        if (purchased != null) {
	            for (String s : purchased) {
	                if ("Repair".equals(s)) {
	                    player.addHealth((int) (Math.random() * 10) + 20);
	                }
	            }
	        }
	        player.setWeaponSlots(shop.exportShipSlots());
	    }
	    else if (" Astroid Belts".equals(currentCell)) {
	    	String input = "";
	    	int events = (int)(Math.random()*4);
	        if(events == 0){
	        	System.out.println("There is a poorly hidden ambush");
	        	input = scanner.nextLine();
	        	input = scanner.nextLine();
		        enemy.setStats(15, 5, new String[]{"rocket"});
		        enemy.unpdateWeaponsBay();
		        player.fight(enemy);
		        coin += 4;
		        coin = (int) Math.round(coin * 1.05);
	        }
	        else if(events == 1){
	        	System.out.println("There is a hidden ambush");
	        	input = scanner.nextLine();
	        	input = scanner.nextLine();
		        enemy.setStats(50, 15, new String[]{"rocket", "lance_rocket", "accelerator"});
		        enemy.unpdateWeaponsBay();
		        player.fight(enemy);
		        coin += 12;
		        coin = (int) Math.round(coin * 1.2);
	        }
	        else if(events == 3){
	        	System.out.println("You found a shop");
	        	input = scanner.nextLine();
	        	input = scanner.nextLine();
	        	shop.importShipSlots(player.weapons.getWeapons());
		        String[] purchased = shop.openShop(coin);
		        if (purchased != null) {
		            for (String s : purchased) {
		                if ("Repair".equals(s)) {
		                    player.addHealth((int) (Math.random() * 10) + 20);
		                }
		            }
		        }
	        }
	        else if(events == 4){
	        	System.out.println("You see a repair shop(+50 hp and +50 shield)");
	        	input = scanner.nextLine();
	        	input = scanner.nextLine();
	        	player.addHealth(50);
	        	player.addShield(50);
	        }
	        else if(events == 5){
	        	System.out.println("You found a unseen black hole");
	        	input = scanner.nextLine();
	        	input = scanner.nextLine();
	        	System.out.println("As you put you ship to full throtal reverese");
	        	System.out.println("You loose 50 hp");
	        	player.addHealth(-50);
	        	if(player.getHealth()<0){
	        		System.out.println("Died to a black hole");
	        	}
	        }
	        else if(events == 5){
	        	System.out.println("You see a white van it says \"FrEe GUn\"");
	        	input = scanner.nextLine();
	        	input = scanner.nextLine();
	        	System.out.println("As you pull up should you enter the van\n0) for yes\n1) for no");
	        	input2 = scanner.nextInt();
	        	if(input2 == 0){
	        		if(Math.random()> .5){
	        			System.out.println("You gain a free gun");
	        			player.weapons.getFreeGun();
	        		}
	        	}
	        	
	        }

	    }
	    map[amount - 1][shipLocation] = events[4];
	    map[amount][shipNewLocation] = events[5];
	    shipLocation = shipNewLocation;
	    print();
	}


	public int getShipLocation(){
		return shipLocation;
	}
	public int getAmount(){
		return amount;
	}
	public void initiateBossBattle(){
		enemy.setStats(250, 51, new String[]{"rocket","lance_rocket","accelerator"});
		enemy.unpdateWeaponsBay();
		player.fight(enemy);
		if(player.getHealth() > 0){
			System.out.println("You win!!!");
			System.out.println("Final Build");
			player.printShipData();
		}
		else{
			System.out.println("Died to Boss");
		}
	}

}
