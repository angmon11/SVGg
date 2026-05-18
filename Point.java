public class Point {
    public double x;
    public double y;

    @Override
    public String toString() {
        return "Point{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }
    public String toSvg(){
        return String.format(
            "<circle cx=\"" + x + "\" cy=\"" + y + "\" r=\"5\" fill=\"black\" />"
        );
    }
    public void translate(double dx, double dy){
        this.x = this.x + dx;
        this.y = this.y + dy;
    }
    public Point translated(double dx, double dy){
        Point newPoint = new Point();
        newPoint.x = this.x + dx;
        newPoint.y = this.y + dy;
        return newPoint;
    }
}
//mr.penis.point >3
