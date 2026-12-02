public abstract class Triangle {
    Point pointA;
    Point pointB;
    Point pointC;
    Line edgeAB;
    Line edgeBC;
    Line edgeAC;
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

    public void setTriangleAttributes(){
        this.edgeAB = new Line(this.pointA, pointB);
        this.edgeAC = new Line(pointA, pointC);
        this.edgeBC = new Line(pointB, pointC);
        this.angleA = 180- (Math.abs(this.edgeAB.getAngle()-this.edgeAC.getAngle()));
        this.angleB = 180- (Math.abs(this.edgeAB.getAngle()-this.edgeBC.getAngle()));
        this.angleC = 180- (Math.abs(this.edgeAC.getAngle()-this.edgeBC.getAngle()));
        this.findCircumference();
        this.findArea();}

    public void findCircumference(){
        this.circumference = this.edgeAB.getLength() + this.edgeBC.getLength() + this.edgeAC.getLength();}

    public void findArea(){
        double semiCirc = this.circumference/2;
        this.area = Math.sqrt(semiCirc*(semiCirc - this.edgeAB.getLength())*(semiCirc - this.edgeAC.getLength())*(semiCirc - this.edgeBC.getLength()));}

    public String toString(){
        String coords = pointA.toString()+pointB.toString()+pointC.toString();
        return coords;}

    public double getAngleA(){return Math.toDegrees(this.angleA);}
    public double getAngleB(){return Math.toDegrees(this.angleB);}
    public double getAngleC(){return Math.toDegrees(this.angleC);}
    public double getCircumference(){return this.circumference;}
    public double getArea(){return this.area;}
    }
