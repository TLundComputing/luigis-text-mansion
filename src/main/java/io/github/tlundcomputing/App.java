package io.github.tlundcomputing;

import java.util.Scanner;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Luigi player = new Luigi();
        Room foyer = new Room("Foyer - Downstairs", "A simple foyer with stairs going up to the next floor", false);
        Room foyerUp = new Room("Foyer - Upstairs", "Still a simple foyer but now upstairs", false);
        Room parlor = new Room("Parlor", "A nicely decorated parlor. Pictures of the family hang on the wall");
        foyer.connectRoom("upstairs", foyerUp);
        foyerUp.connectRoom("downstairs", foyer);
        foyerUp.connectRoom("forward", parlor);
        Room currentRoom = foyer;
        while(!player.isDead()){
          System.out.println(currentRoom.toString() + "\n");
          currentRoom.showDirections();
          System.out.print("> ");
          String direction = input.nextLine();
          if(direction.equalsIgnoreCase("exit")){
            System.out.println("You did not save Mario - Goodnight!");
            break;
          } else {
            currentRoom = currentRoom.move(direction);
          }
          System.out.println();
        }
    }
}
