package io.github.tlundcomputing;

public class Luigi {
  
  private int health;
  private int money;
  
  public Luigi(){
    health = 100;
    money = 0;
  }
  
  public void speak(){
    System.out.println("[Luigi]: MAAAARRRIIOOOOOO!");
  }
  
  public void damageLuigi(int hits){
    health = health - hits;
  }
  
  public void healLuigi(int add){
    health = health + add;
  }
  
  public boolean isDead(){
    return health <= 0;
  }
  
}
