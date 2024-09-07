package Processor;

public class Location {
  private int x;
  private int y;

  public Location(int x, int y) {
    this.x = x;
    this.y = y;
  }

  public Location(Location location) {
    setX(location.x);
    setY(location.y);
  }

  public Location clone(){
    return new Location(this);
  }

  public int x() {
    return x;
  }

  public void setX(int x) {
    this.x = x;
  }

  public int y() {
    return y;
  }

  public void setY(int y) {
    this.y = y;
  }

  public Location add(Location location){
    Location result = this.clone();

    result.setY(result.y() + location.y());
    result.setX(result.x() + location.x());

    return  result;
  }

  public Location sub(Location location){
    Location result = this.clone();

    result.setY(result.y() - location.y());
    result.setX(result.x() - location.x());

    return  result;
  }

  public static Boolean isInBoard (Location location,int boardSize){
    return location.x()<boardSize && location.x()>=0 && location.y()<boardSize && location.y()>=0;
  }
}
