package shape.polygon;

import point.Point;

import static java.lang.Math.PI;

public class Triangle extends Polygon{
    public Triangle(Point centre, double length) {
        super(centre, length);
        verticeNum = 3;
    }


    @Override
    public double parallelToX() {
        return PI/2;
    }
}
