public class IsoscelesTriangle extends Triangle{
    public IsoscelesTriangle(Point pointA, double base, double height){
        this.pointA = pointA;
        this.pointB = new Point (pointA.getX() + (base/2), pointA.getY() + height);
        this.pointC = new Point (pointA.getX() + base, pointA.getY());
        this.setTriangleAttributes();
    }

    @Override
    public String toString(){
        double baseAngle = this.getAngleA();
        return super.toString() + " with a base angle: " + baseAngle + " degrees";
    }
}

