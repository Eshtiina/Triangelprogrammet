public class RightAngledTriangle extends Triangle{

    public RightAngledTriangle(Point pointA, double edgeAB, double edgeAC){
        this.pointA = pointA;
        this.pointB = new Point (pointA.getX(), pointA.getY() + edgeAB);
        this.pointC = new Point (pointA.getX() + edgeAC, pointA.getY());
        this.setTriangleAttributes();}


}
