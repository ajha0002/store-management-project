/*
 * This represents just VideoGames (Subclass of Game)
 * contains the boolean isOnline
 */
public class VideoGame extends Game {
  
  // add 1 instance variable
  public boolean isOnline;

  
  // no-Argument constructor (assign instance variable a default value)
  public VideoGame() {
    super();
    this.isOnline = false;
  }

  // parameterized constructor (assigns each instance variable a parameter value)  
  public VideoGame(String name, double price, int stock, boolean isOnline) {
    super(name, price, stock);
    this.isOnline = isOnline;
  }

  // add accessor methods for each instance variable
  public boolean getIsOnline() {
    return isOnline;
  }

  // mutator methods for instance variable
  public void setIsOnline (boolean newIsOnline) {
     isOnline = newIsOnline;
  }

  /* updates the toString method 
  *adds this classes instance variable's state
  */
  public String toString() {
    return super.toString() + "\nOnline game? " + this.isOnline;
  }
}