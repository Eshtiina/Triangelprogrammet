
public class Main{
    public static void main(){

    Point a = new Point(2, 1.5);
    Point b = new Point(-2, 1.5);
    Point c = new Point(2, -1.5);
    Point d = new Point(-2, -1.5);

    Line ab = new Line(a,b);
    Line ac = new Line(a,c);
    Line  ad= new Line(a,d);
    Line bc = new Line(b,c);
    Line bd = new Line(b,d);
    Line cd = new Line(c,d);

    Triangle test1 = new RightAngledTriangle(a, 5, 8);

    System.out.println(test1.getAngleA());
    System.out.println(test1.edgeAB.getAngle());
    System.out.println(test1.edgeAC.getAngle());
    System.out.println(test1.getAngleB());
    System.out.println(test1.getAngleC());
    System.out.println(test1.edgeAB.toString());
    System.out.println(test1.edgeAC.toString());
    System.out.println(test1.edgeBC.toString());
    System.out.println(test1.toString());










    }



}
