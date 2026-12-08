package point;

import static java.lang.Math.pow;
import static java.lang.Math.sqrt;

public class Point {
    private final double x;
    private final double y;


    public Point(double x, double y){
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double pointDistance(Point other){
        return sqrt(pow(other.getX() - this.getX(), 2) + pow(other.getY() - this.getY(), 2));
    }

}
