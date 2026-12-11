public abstract class Triangle implements Printable {
    protected Point pointA;
    protected Point pointB;
    protected Point pointC;
    protected Line edgeAB;
    protected Line edgeBC;
    protected Line edgeAC;
    protected double circumference;
    protected double area;
    protected double angleA;
    protected double angleB;
    protected double angleC;

    public Triangle() {
        this.pointA = new Point(0,0);
        this.pointB = new Point(1,1);
        this.pointC = new Point(2,0);}

    public Triangle(Point pointA, Point pointB, Point  pointC) {
        this.pointA = pointA;
        this.pointB = pointB;
        this.pointC = pointC;

        this.setTriangleAttributes();}

    protected void setTriangleAttributes(){
        this.edgeAB = new Line(this.pointA, pointB);
        this.edgeAC = new Line(pointA, pointC);
        this.edgeBC = new Line(pointB, pointC);
        this.angleA = Math.abs(180-(this.edgeAB.getAngle()+this.edgeAC.getAngle()));
        this.angleB = Math.abs(180-(this.edgeAB.getAngle()+this.edgeBC.getAngle()));
        this.angleC = Math.abs(180-(this.edgeAC.getAngle()+this.edgeBC.getAngle()));
        this.findCircumference();
        this.findArea();}

    protected void findCircumference(){
        this.circumference = this.edgeAB.getLength() + this.edgeBC.getLength() + this.edgeAC.getLength();}

    protected void findArea(){
        double semiCirc = this.circumference/2;
        this.area = Math.sqrt(semiCirc*(semiCirc - this.edgeAB.getLength())*(semiCirc - this.edgeAC.getLength())*(semiCirc - this.edgeBC.getLength()));}

    @Override
    public String toString(){
        String coords = pointA.toString()+pointB.toString()+pointC.toString();
        return coords;}

    public String getAngles(){
        String angles = "A: "+ Double.toString(angleA)+", B: "+ Double.toString(angleB)+", C: "+ Double.toString(angleC);
        return angles;
    }

    public double getAngleA(){return this.angleA;}
    public double getAngleB(){return this.angleB;}
    public double getAngleC(){return this.angleC;}
    public double getCircumference(){return this.circumference;}
    public double getArea(){return this.area;}
    }
