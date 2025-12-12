/**
 * This represents just BoardGames (Subclass of Games)
 * contains the boolean needsDice
 */
public class BoardGame extends Game {

  // add 1 instance variable
  public boolean needsDice;


  //no-Argument constructor (assigns each instance variable a default value)
  public BoardGame() {
    super();
    needsDice = false;
  }


  // parameterized constructor (assign each instance variable a parameter value)
  public BoardGame(String name, double price, int stock, boolean needsDice) {
    super(name, price, stock);
    this.needsDice = needsDice;
  }

  // accessor methods for each instance variable
  public boolean getNeedsDice() {
    return needsDice;
  }


  //add mutator methods for each instance variable
  public boolean setNeedsDice(boolean newNeedsDice) {
    return needsDice = newNeedsDice;
  }


  /* updates the toString method
  * adds this classes instance variable's state
  */
  public String toString() {
    return super.toString() + "\nRequires dice to play: " + this.needsDice;
  }
  
}