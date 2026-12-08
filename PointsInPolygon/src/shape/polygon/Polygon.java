package shape.polygon;

import point.Point;
import shape.Circle;
import shape.Shape;

import java.util.ArrayList;
import java.util.Locale;

import static java.lang.Math.*;

public abstract class Polygon extends Shape {
    private ArrayList<Point> vertices = new ArrayList<>();

    public Polygon(Point centre, double length) {
        super(centre, length);
    }


    public void verticeCoords(){
        for (int i = 0; i < getVerticeNum(); i++){
            Circle outCircle = new Circle(centre, length);

            double angle = 2 * PI / getVerticeNum();
            double x = centre.getX() + outCircle.outRadius(length, getVerticeNum()) * cos(angle * i + parallelToX());
            double y = centre.getY() + outCircle.outRadius(length, getVerticeNum()) * sin(angle * i + parallelToX());
            Point vertice = new Point(x,y);

            //System.out.printf("x: %.2f y: %.2f%n", vertice.getX(), vertice.getY());
            vertices.add(vertice);
        }
    }

    @Override
    public boolean includesPoint(Point point){
        int j = vertices.size() - 1;

        for (int i = 0; i < vertices.size(); i++){
            double vertexPointDistance = vertices.get(i).pointDistance(point);
            double pointPreviousDistance = vertices.get(j).pointDistance(point);
            if (vertexPointDistance == 0) { return true;}

            double vertexPointAngle = toDegrees( acos( (pow(length, 2) + pow(vertexPointDistance, 2) - pow(pointPreviousDistance, 2))  / (2  * length * vertexPointDistance) ));

            while (vertexPointAngle < 0) { vertexPointAngle += 360; }
            if(vertexPointAngle > innerAngle()){
                return false;
            }

            j = i;
        }
        return true;
    }

    public int innerAngle(){
        return ((verticeNum - 2) * 180) / verticeNum;
    }

    @Override
    public void printCoords(){
        System.out.printf("Center: x: %.2f y: %.2f\tSide length: %.2f%n", centre.getX(), centre.getY(), length);

        for (Point vertex : vertices){
            System.out.printf("x: %.2f y: %.2f%n", vertex.getX(), vertex.getY());
        }

        System.out.println("Copy to desmos:");
        for (int i = 0; i < verticeNum; i++){
            if (i != verticeNum-1) {
                System.out.printf(Locale.US, "(%.2f , %.2f),", vertices.get(i).getX(), vertices.get(i).getY());
            } else{
                System.out.printf(Locale.US, "(%.2f , %.2f)%n%n", vertices.get(i).getX(), vertices.get(i).getY());
            }
        }
    }

    public abstract double parallelToX();

}
