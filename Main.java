import javax.xml.crypto.dsig.spec.XSLTTransformParameterSpec;

public class Main {
    public static void main(String[] args){
//        Point p = new Point();
//        p.x = 12.0;
//        p.y = 13.1;
//        System.out.println("Dot 1: " + p.toString());
//        System.out.println("In SVG: " + p.toSvg());
//        p.translate(2,-2);
//        System.out.println("dot 1 after (2-2): " + p.toString());
//        Point p2 = p.translated(3,6);
//        System.out.println("after translated: " + p2.toString());
//        Point pt1 = new Point();
//        pt1.x = 0.0;
//        pt1.y = 0.0;
//        Point pt2 = new Point();
//        pt2.x = 3.0;
//        pt2.y = 4.0;
//        Segment segment = new Segment();
//        segment.p1 = pt1;
//        segment.p2 = pt2;
//        double plength = segment.length();
//        System.out.println("P1: " + pt1.toString());
//        System.out.println("P2: " + pt2.toString());
//        System.out.println("Length: " + plength);
        // mr penis >3
        Point pt1 = new Point(); pt1.x = 0; pt1.y = 0;
        Point pt2 = new Point(); pt2.x = 3; pt2.y = 4;
        Segment seg1 = new Segment();
        seg1.p1 = pt1; seg1.p2 = pt2;
        Point pt3 = new Point(); pt3.x = 0; pt3.y = 0;
        Point pt4 = new Point(); pt4.x = 0; pt4.y = 10;
        Segment seg2 = new Segment();
        seg2.p1 = pt3; seg2.p2 = pt4;
        Segment[] mySegments = {seg1, seg2};
        Segment longest = Segment.maxSegment(mySegments);
        System.out.println("Довжина першого відрізка: " + seg1.length());
        System.out.println("Довжина другого відрізка: " + seg2.length());
        System.out.println("Найдовший відрізок має довжину: " + longest.length());

    }
}