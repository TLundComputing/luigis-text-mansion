package io.github.tlundcomputing;

import java.util.HashMap;

/**
 * Room Class
 */
public class Room {
    
    private String name;
    private boolean locked;
    private String description;
    private HashMap<String, Room> map;
    
    public Room(String pName, String pDescription){
      name = pName;
      description = pDescription;
      locked = true;
      map = new HashMap<>();
    }
    
    public Room(String pName, String pDescription, boolean pLocked){
      name = pName;
      description = pDescription;
      locked = pLocked;
      map = new HashMap<>();
    }
    
    @Override
    public String toString(){
      String toReturn = name;
      toReturn += "\n=============\n";
      toReturn += description;
      return toReturn;
    }
    
    public void connectRoom(String direction, Room room){
      map.put(direction, room);
    }
    
    public Room move(String direction){
      Room returnVal = map.get(direction);
      if (returnVal == null){
        System.out.println("You can't go that way");
        return this;
      } else if(returnVal.isLocked()){
        System.out.println("The door is locked, you can't proceed");
        return this;
      } else {
        return returnVal;
      }
    }
    
    public boolean isLocked(){
      return locked;
    }
    
    public String getName(){
      return name;
    }
    
    public void showDirections(){
      System.out.println("Directions");
      System.out.println("============");
      for(String key : map.keySet()){
        System.out.println(key + ": " + map.get(key).getName());
      }
    }
    
}
