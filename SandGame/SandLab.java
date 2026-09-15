import java.awt.Color;

public class SandLab
{
  //add constants for particle types here
  public static final int EMPTY = 0;
  public static final int METAL = 1;
  public static final int SAND = 2;
  public static final int WATER = 3;
  public static final int FIRE = 4;
  public static final int ICE = 5;
  public static final int EXPLOSIVE = 6;

  private int[][] grid;
  private SandDisplay display;

  /**
   * Constructor for SandLab
   * @param numRows The number of rows to start with
   * @param numCols The number of columns to start with;
   */
  public SandLab(int numRows, int numCols)
  {
    String[] names;
    // Change this value to add more buttons
    names = new String[7];
    // Each value needs a name for the button
    names[EMPTY] = "Empty";
    names[METAL] = "Metal";
    names[SAND] = "Sand";
    names[WATER] = "Water";
    names[FIRE] = "Fire";
    names[ICE] = "Ice";
    names[EXPLOSIVE] = "Explosive";
    
    //initialize the data member grid with same dimensions
    grid = new int[numRows][numCols];
    
    display = new SandDisplay("Falling Sand", numRows, numCols, names);
  }
  
  //called when the user clicks on a location using the given tool
  private void locationClicked(int row, int col, int tool)
  {
    //Assign the values associated with the parameters to the grid
    grid[row][col] = tool;
   
  }
  //update display
  public void updateDisplay()
  {
    //rows loop
    for (int r = 0; r < grid.length; r++)
    {
      //columns loop
      for (int c = 0; c < grid[0].length; c++)
      {
        //value is grids current material
        int value = grid[r][c];
        //set color accordingly to material
        if (value == EMPTY){
          display.setColor(r, c, Color.BLACK);
        }
        else if (value == METAL){
          display.setColor(r, c, Color.GRAY);
        }
        else if (value == SAND){
          display.setColor(r, c, Color.YELLOW);
        }
        else if (value == WATER){
          display.setColor(r, c, Color.BLUE);
        }
        else if (value == FIRE){
          display.setColor(r,c, Color.ORANGE);
        }
        else if(value == ICE){
          display.setColor(r,c, Color.CYAN);
        }
        else if(value == EXPLOSIVE){
          display.setColor(r,c, Color.RED);
        }
      }
    }
  }

  //called repeatedly.
  //causes one random particle in grid to maybe do something.
  public void step()
  {
    int row = (int)(Math.random() * grid.length);
    int col = (int)(Math.random() * grid[0].length);

    int current = grid[row][col];

    if (current == SAND){
      if (row < grid.length - 1){
        if (grid[row + 1][col] == EMPTY){
          grid[row + 1][col] = SAND;
          grid[row][col] = EMPTY;
        }
      }
    if (row < grid.length - 1) {
      if (grid[row+1][col] == EMPTY) {
        grid[row+1][col] = SAND;
        grid[row][col] = EMPTY;
        return;
      }
    if (grid[row+1][col] == WATER) {
      grid[row+1][col] = SAND;
      grid[row][col] = WATER;
      return;
    }
  }
    }
  if (current == WATER) {
    if (row < grid.length - 1){
      if (grid[row + 1][col] == EMPTY){
          grid[row + 1][col] = WATER;
          grid[row][col] = EMPTY;
          return;
      }
      if (grid[row + 1][col] == SAND){
          grid[row + 1][col] = SAND;
          grid[row][col] = WATER;
          return;
      }
      int dir = 0;
      if (Math.random() < 0.5) {
        dir = -1;
      }
      else{
        dir = 1;
      }
        if (col + dir >= 0 && col + dir < grid[0].length && grid[row + 1][col + dir] == EMPTY) {
          grid[row + 1][col + dir] = WATER;
          grid[row][col] = EMPTY;
          return;
        }
    }
    if (col > 0 && grid[row][col - 1] == EMPTY) {
      grid[row][col-1] = WATER;
      grid[row][col] = EMPTY;
      return;
    }

    if (col < grid[0].length-1 && grid[row][col + 1] == EMPTY) {
      grid[row][col + 1] = WATER;
      grid[row][col] = EMPTY;
      return;
    }
  }
  try{
  if(current == FIRE){
    if(grid[row][col+1] == WATER){
      grid[row][col] = METAL;
    }
    if(grid[row][col+1] == ICE){
      grid[row][col] = EMPTY;
      grid[row][col + 1] = EMPTY;
    }
  }
}
catch(IndexOutOfBoundsException e){
  
}
  try{
    if(current == EXPLOSIVE){
      grid[row][col] = EMPTY;
      grid[row + 1][col] = EMPTY;
      grid[row + 1][col + 1] = EMPTY;
      grid[row][col+1] = EMPTY;
      grid[row-1][col] = EMPTY;
      grid[row -1][col - 1] = EMPTY;
      grid[row][col-1] = EMPTY;
      grid[row][col-1] = EMPTY;
    }
  }
    catch(IndexOutOfBoundsException e){

  }
}
  
  //do not modify this method!
  public void run()
  {
    while (true) // infinite loop
    {
      for (int i = 0; i < display.getSpeed(); i++)
      {
        step();
      }
      updateDisplay();
      display.repaint();
      display.pause(1);  //wait for redrawing and for mouse
      int[] mouseLoc = display.getMouseLocation();
      if (mouseLoc != null)  //test if mouse clicked
      {
        locationClicked(mouseLoc[0], mouseLoc[1], display.getTool());
      }
    }
  }
}
