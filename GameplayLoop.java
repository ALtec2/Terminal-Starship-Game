import java.util.Scanner;
public class GameplayLoop{
	private MapSystem m = new MapSystem();
	private boolean gameOver = false;
	private Scanner scanner = new Scanner(System.in);
	private int input;
	public GameplayLoop(){
		m.print();
		while(!gameOver){
			travel();
		}
	}

	public void travel() {
    if (m.getAmount() >= 12) { // Rows 0..11 can step to row 12; row 12 is the last row
        gameOver = true;
        System.out.println("Boss Time!");
        m.initiateBossBattle();
        return;
    }

    System.out.println("Where would you like to go");
    int currentCol = m.getShipLocation();

    if (currentCol == 0) {
        System.out.println("You can only go to sector 0 or 1\npick one:");
        input = scanner.nextInt();
        while (input != 0 && input != 1) {
            System.out.println("You may only travel to sector 0 or 1: ");
            input = scanner.nextInt();
        }
    } else if (currentCol == 1) {
        System.out.println("You can go to any sector (0, 1, or 2)\npick one:");
        input = scanner.nextInt();
        while (input < 0 || input > 2) {
            System.out.println("You may only travel to sector 0, 1, or 2: ");
            input = scanner.nextInt();
        }
    } else {
        System.out.println("You can only go to sector 1 or 2\npick one:");
        input = scanner.nextInt(); 
        while (input != 1 && input != 2) {
            System.out.println("You may only travel to sector 1 or 2: ");
            input = scanner.nextInt();
        }
    }

    m.updateMap(input);
}

}
