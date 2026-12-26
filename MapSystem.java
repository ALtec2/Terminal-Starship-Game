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

	public void updateMap(int shipNewLocation){
		amount ++;
		if(map[amount][shipNewLocation].equals("Starter Worlds")){
			enemy.setStats(15, 5, new String[]{"Rocket"});
			enemy.unpdateWeaponsBay();
			player.fight(enemy);
			coin += 15;
			coin *= 1.05;
		}
		if(map[amount][shipNewLocation].equals(" Trader Ship  ")){
			for(String s: openShop(coin)){
				if(s.equals("Repair")){
					player.addHealth((int)(Math.random*10)+20);
				}
				else if(s.equals("   rocket(3)   ")){
					
				}
			}
		}
		map[amount-1][shipLocation] = events[4];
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

}
