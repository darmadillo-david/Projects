package shape.polygon;

import point.Point;

import static java.lang.Math.PI;

public class Square extends Polygon {
    public Square(Point centre, double length) {
        super(centre, length);
        verticeNum = 4;
    }


    @Override
    public double parallelToX() {
        return PI/4;
    }
}
