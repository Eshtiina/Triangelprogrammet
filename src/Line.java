public class Line{
    Point startPoint;
    Point endPoint;
    private double xDifference;
    private double yDifference;
    private double length;
    private double angle;

    public Line(Point point1, Point point2){
        this.startPoint = point1;
        this.endPoint = point2;
        this.setLineAttributes();}

    private void setLineAttributes(){
        this.xDifference = this.startPoint.getX() - this.endPoint.getX();
        this.yDifference = this.startPoint.getY() - this.endPoint.getY();
        this.length = Math.hypot(this.xDifference,this.yDifference);
        this.angle = Math.toDegrees((Math.atan2(this.yDifference, this.xDifference)+ Math.PI) % Math.PI);}

    public void extendLength(double multiplyBy){
        this.startPoint.setX((multiplyBy * Math.cos(this.angle) * this.length) + this.endPoint.getX());
        this.startPoint.setY((multiplyBy * Math.sin(this.angle) * this.length) + this.endPoint.getY());
        this.setLineAttributes();}

    public boolean isParallel(Line toCheck){
        if ((this.angle - toCheck.getAngle() == 0 )|| (this.angle - toCheck.getAngle() > 0.001)){return true;}
        else return false;}

    @Override
    public String toString(){
        String length = Double.toString(this.length);
        return length;}

    public void setStartPoint(Point newPoint){
        this.startPoint = newPoint;
        this.setLineAttributes();}

    public void setEndPoint(Point newPoint){
        this.endPoint = newPoint;
        this.setLineAttributes();}

    public double getXDifference(){return this.xDifference ;}
    public double getYDifference(){return this.yDifference;}
    public double getLength(){return this.length;}
    public double getAngle(){return this.angle;}
}
