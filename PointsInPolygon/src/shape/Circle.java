package shape;

import point.Point;

import java.util.Locale;

import static java.lang.Math.*;

public class Circle extends Shape {
    private double radius;

    public Circle(Point centre, double length) {
        super(centre, length);
        verticeNum = 0;
    }

    public double getRadius() {
        return radius = length;
    }


    //Sokszög köréírt kör sugara
    public double outRadius(double sideLength, int verticeNum){
        if (verticeNum == 0) {
            return radius;
        } else {
            return sideLength / (2 * sin(PI/verticeNum));
        }
    }

    @Override
    public boolean includesPoint(Point point) {
        return point.pointDistance((centre)) <= getRadius();
    }

    @Override
    public void printCoords() {
        System.out.printf(Locale.US, "Center: x: %.2f y: %.2f\tRadius: %.2f%n", centre.getX(), centre.getY(), getRadius());

        System.out.println("Copy to desmos:");
        System.out.printf(Locale.US, "(x-%.2f)² + (y-%.2f)² = %.2f²%n%n", centre.getX(), centre.getY(), getRadius());
    }

}
