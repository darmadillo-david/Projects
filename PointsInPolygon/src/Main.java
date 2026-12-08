import point.Point;
import shape.Circle;
import shape.Shape;
import shape.polygon.Hexagon;
import shape.polygon.Square;
import shape.polygon.Triangle;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    public static void main() {

        ArrayList<Shape> shapes = new ArrayList<>();

        //File kiválasztása
        Scanner giveName = new Scanner(System.in);
        System.out.println("Please give the name of the text file you want to read the polygons from (name.txt):");
        String filename = giveName.nextLine();

        //File beolvasás
        File input = new File("data\\" + filename);
        System.out.println("\nReading the file...\n");
        try (Scanner scanner = new Scanner(input)) {
            int shapeNum = Integer.parseInt(scanner.nextLine());
            if (shapeNum < 1) {
                System.out.println("The file doesn't have any shapes!");
                System.exit(1);
            }
            for (int i = 0; i < shapeNum; i++) {
                String line = scanner.nextLine();
                String[] data = line.split(" ");
                double x = Double.parseDouble(data[1]);
                double y = Double.parseDouble(data[2]);
                double length = Double.parseDouble(data[3]);
                if (length < 0){
                    System.out.println("The length can't be negative\n");
                    continue;
                }

                switch (data[0]) {
                    case "C":
                        Circle circle = new Circle(new Point(x, y), length);
                        shapes.add(circle);
                        System.out.println("Circle");
                        circle.printCoords();
                        break;
                    case "S":
                        Square square = new Square(new Point(x, y), length);
                        square.verticeCoords();
                        shapes.add(square);
                        System.out.println("Square");
                        square.printCoords();
                        break;
                    case "T":
                        Triangle triangle = new Triangle(new Point(x, y), length);
                        triangle.verticeCoords();
                        shapes.add(triangle);
                        System.out.println("Triangle");
                        triangle.printCoords();
                        break;
                    case "H":
                        Hexagon hexagon = new Hexagon(new Point(x, y), length);
                        hexagon.verticeCoords();
                        shapes.add(hexagon);
                        System.out.println("Hexagon");
                        hexagon.printCoords();
                        break;
                    default:
                        System.out.println("Incorrect shape identifier.\n");

                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("The file could not be located.");
            System.exit(1);
        } catch (NumberFormatException e) {
            System.out.println("The number formatting in the file are incorrect.");
            System.exit(1);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Incorrect file format, not enough data.");
            System.exit(1);
        } catch (NoSuchElementException e) {
            System.out.println("The file is either empty, or has lass shapes than given!");
            System.exit(1);
        }


        //Pont megadása
        if (shapes.isEmpty()) {
            System.out.println("No correct shape was given.");
            System.exit(1);
        }

        System.out.println("\nWhat point would you like to check?");
        Point point = null;
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("X: ");
            double pointX = scanner.nextDouble();
            System.out.print("Y: ");
            double pointY = scanner.nextDouble();
            point = new Point(pointX, pointY);
        } catch (InputMismatchException e) {
            System.out.println("Incorrect coordinates, you need to input a number!");
            System.exit(1);
        }


        //Kiírás
        int included = 0;
        for (Shape shape : shapes){
            if (shape.includesPoint(point)) {
                included++;
            }
        }
        System.out.println("\nConclusion:");
        System.out.println(included + " shape includes the given point");
    }
}
