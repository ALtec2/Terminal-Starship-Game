public class playerShip{
	private int health = 100;
	private int shield = 50;
	private String[] slots = new String[5];
	private String[] spaceshipImage = {
"          ▒▒▒▒▒▒▒▒▒▒▒▒▒▒                           |\n    ░░░░▒▒▓▓          ▒▒▒▒▒▒▒▒▒▒                   |\n  ░░▒▒▒▒▓▓▓▓                  ▓▓▓▓▓▓▓▓             |\n    ░░▒▒▓▓▓▓                        ▒▒▒▒▒▒         |\n          ▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒     |\n\n", 
"          ▒▒▒▒▒▒▒▒▒▒▒▒▒▒                  ░░░░     |\n        ░░▓▓          ▒▒▒▒▒▒▒▒▒▒        ░░▒▒▒▒░░   |\n    ░░▒▒▓▓▓▓                  ▓▓▓▓▓▓▓▓░░▒▒▓▓▓▓▒▒░░ |\n      ░░▒▒▓▓                        ▒▒▒▒▓▓▓▓▒▒░░   |\n          ▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒     |\n\n",
"          ▒▒▒░░░░░░░░░░░░                          |\n        ░░▓▓          ░░░░░░░░░░░░                 |\n        ░░▓▓                  ▓▓▓▓▓▓▓▓             |\n        ░░▓▓                        ░░░░░░         |\n          ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░    |\n\n"
	};
	public playerShip(){ 
		System.out.print(spaceshipImage[0]);
		System.out.print(spaceshipImage[1]);
		System.out.print(spaceshipImage[2]);
	}
}