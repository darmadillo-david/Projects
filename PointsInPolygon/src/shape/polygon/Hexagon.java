package shape.polygon;

import point.Point;

public class Hexagon extends Polygon{
    public Hexagon(Point centre, double length) {
        super(centre, length);
        verticeNum = 6;
    }


    @Override
    public double parallelToX() {
        return 0;
    }
}
