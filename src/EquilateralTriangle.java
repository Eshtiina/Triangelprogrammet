public class EquilateralTriangle extends Triangle{

    public EquilateralTriangle(Point pointA, double edge){
        this.pointA = pointA;
        this.pointB = new Point (pointA.getX() + (edge/2), pointA.getY() + (Math.sqrt(0.75)*edge));
        this.pointC = new Point (pointA.getX() + edge, pointA.getY());
        this.setTriangleAttributes();}
}

