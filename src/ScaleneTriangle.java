public class ScaleneTriangle extends Triangle {

    public ScaleneTriangle(Point pointA, Point pointB, Point pointC) {
        this.pointA = pointA;
        this.pointB = pointB;
        this.pointC = pointC;
        this.setTriangleAttributes();
        if (isScalene() == false){
            this.pointA = new Point(0,0);
            this.pointB = new Point(0,2);
            this.pointC = new Point(3,0);}
    }

    private boolean isScalene(){
        if (edgeAB == edgeAC || edgeAB == edgeBC || edgeAC == edgeBC){return false;}
        else{return true;}}
}
