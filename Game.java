/**
 * Every item/service will have this information
 *
 * Game class to represent store
 * with instance variables that the BoardGame and VideoGame classes will inherit
 *
 * All games have:
 * - Name of the Game [String]
 * - Price [double]
 * - Copies/number in stock [int]
 */
public class Game {
  
  // 3 instance variables
  private String name;
  private double price;
  private int stock;

  // No-Argument constructor (assigns each instance variable a default value)
  public Game() {
    this("null", 0.00, 0);
  }

  // Parameterized constructor (assigns each instance variable a parameter value)
  public Game(String name, double price, int stock) {
    this.name = name;
    this.price = price;
    this.stock = stock;
  }


  // Accessor methods for each instance variable
  public String getName() {
    return name;
  }

  public double getPrice() {
    return price;
  }

  public int getStock() {
    return stock;
  }

  // Mutator methods for each instance variable
  public void setName(String newName) {
    name = newName;
  }

  public void setPrice(double newPrice) {
    price = newPrice;
  }

  public void setStock(int newStock) {
    stock = newStock;
  }


  // Updates the toString method to add this classes instance variable's state
  public String toString() {
    return "Name: " + name + "\nPrice: " + price + "\nStock: " + stock;
  }
  
}