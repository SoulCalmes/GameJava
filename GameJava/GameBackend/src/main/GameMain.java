package main;

import java.util.Scanner;

public class GameMain {
	public GameMain() {
		Scanner scanner = new Scanner(System.in);
	    System.out.print("Enter your player name: ");
	    String name = scanner.nextLine();
	    Player player = new Player(name);
	    Game game = new Game(player);
	    game.start();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 new GameMain();
	}

}
