import java.util.Scanner;

public class StoreRunner {
  public static void main(String[] args) {

    // Creates a Scanner object 
    Scanner input = new Scanner(System.in);
    Game num1= new Game("Operation", 33.99, 25);
    System.out.print("What price are you looking to pay for a game?");
    double newPrice = input.nextDouble(); // mutator method, allows user to input the price they'd like to pay 
    num1.setPrice(newPrice);

//initializes 2 game objects
Game num2 = new Game("TicTacToe", 18.99, 15);
Game num3 = new Game("Deck of Cards", 8.99, 20);

//initializes 3 boardgame objects
BoardGame a = new BoardGame("Snakes n Ladders", 12.99, 15, true);
BoardGame b = new BoardGame("Trouble", 14.99, 20, true);
BoardGame c = new BoardGame("Ticket To Ride", 29.99, 20, false);

// initializes 3 video game objects
VideoGame A = new VideoGame("Call of Duty: Modern Warfare II", 69.99, 15, true);
VideoGame B = new VideoGame("Sekiro: Shadows Die Twice", 59.99, 10, false);
VideoGame C = new VideoGame("Shadow of the Colossus", 29.99, 15, false);
    
//Prints objects to console
System.out.println(num1);
System.out.println(num2);
System.out.println(num3);
System.out.println(a);
System.out.println(b);
System.out.println(c);
System.out.println(A);
System.out.println(B);
System.out.println(C);

    // Closes the Scanner object
    input.close();
    
  }
}