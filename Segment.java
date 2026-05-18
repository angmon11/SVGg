public class Segment {
    public Point p1;
    public Point p2;

    public double length(){
        double dx = p2.x - p1.x;
        double dy = p2.y - p1.y;
        double res = Math.sqrt(Math.pow(dx,2) + Math.pow(dy,2));
        return res;
    }
    public static Segment maxSegment(Segment[] arr){
        if(arr == null || arr.length == 0){
            return null;
        }
        Segment max = arr[0];
        for(int i =0; i< arr.length; i++){
            if(arr[i].length() > max.length() ){
                max = arr[i];
            }
        }
        return max;
    }
}
//mr.penis.segment >3
