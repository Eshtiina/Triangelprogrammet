public class Point implements Printable {
    // x and y coordinates, distance from (0,0)
   private double x;
    private double y;
    private double distanceFromO;

    public Point(double x, double y){
        this.x = x;
        this.y = y;
        this.distanceFromO = Math.hypot(this.x, this.y);
    }

    public void moveHorizontal(double xMovementSize){
        this.x += xMovementSize;
    }
    public void moveVertical(double yMovementSize){
        this.y += yMovementSize;
    }

    @Override
    public String toString(){
        String x = Double.toString(this.x);
        String y = Double.toString(this.y);
        return "("+x+","+y+")";}

    public void setX(double newX){this.x = newX;}
    public void setY(double newY){this.y = newY;}

    public double getX(){return this.x;}
    public double getY(){return this.y;}
    public double getDistance(){return this.distanceFromO;}
}
