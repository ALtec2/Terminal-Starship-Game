import java.util.Scanner;
public class Shop{
	private String[] weapons= new String[]{
		"   rocket(3)   ",
		"lance rocket(6)",
		" accelerator(6)",
		"     Empty     "
	};
	private String[] weaponStocks = new String[3];
	private String[] boughtItems = new String[5];
	private Scanner scanner = new Scanner(System.in);
	private int input = 0;
	private int count = 0;
	public Shop(){
		;
	}
	public String[] openShop(int coin){
		stockShop();
		System.out.println("You have "+ coin+" Coins")
		while(input != 6){
			print();
			input = scanner.nextInt();
			if(input == 0){
				 boughtItems[count] = "Repair";
				 count++;
			}
			else if(input == 4){
				System.out.println("Leaving Shop"); 
				return boughtItems;
			}
			else{
				boughtItems[count] = weaponStocks[input-1];
				weaponStocks[input-1] = weapons[3];
			}
		}
		return boughtItems;
	}
	public void stockShop(){
		for(int x = 0; x < weaponStocks.length;x++){
			weaponStocks[x] = weapons[(int)(Math.random()*3)];
		}
	} 
	public void print(){
		System.out.println("Shop");
		System.out.println("Repiar Ship(20-30 hp)(0)");
		System.out.println("________________________\n");
		int count = 1;
		for(String s: weaponStocks){
			System.out.println(s+ " ("+count+")");
			count++;
		}
		System.out.println("________________________");
		System.out.println("Leave Shop(4)");
	}
}