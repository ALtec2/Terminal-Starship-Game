public class MapSystem{
	private int shipLocation = 1;
	private int amount = 0;
	private String[][]map = new String[13][3];
	private String[] events = {
		"Starter Worlds",//40%
		"  Hive Worlds ",//25%
		" Astroid Belts",//25%
		"  Trader Ship ",//10%
		"              ",//Empty
		"     Ship     " //Ship's Current Location
	};

	public MapSystem(){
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
		map[amount-1][shipLocation] = events[4];
		map[amount][shipNewLocation] = events[5];
		shipLocation = shipNewLocation;
		print();
	}

	public int getShipLocation(){
		//System.out.println(shipLocation);
		return shipLocation;
	}
	public int getAmount(){
		return amount;
	}





}