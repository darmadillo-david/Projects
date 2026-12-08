package shape;

import point.Point;

import java.lang.reflect.Array;
import java.util.ArrayList;

public abstract class Shape {
    public Point centre;
    public double length;
    public int verticeNum;
    //public ArrayList<Shape> shapes;

    public Shape(Point centre, double length){
        this.centre = centre;
        this.length = length;
    }

    public int getVerticeNum(){ return verticeNum; }

    public abstract boolean includesPoint(Point point);

    public abstract void printCoords();

}

