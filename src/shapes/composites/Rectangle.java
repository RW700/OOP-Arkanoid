package shapes.composites;

import shapes.primitives.Line;
import shapes.primitives.Point;

/**
 * Represents a rectangle defined by its upper-left corner, width, and height.
 */
public class Rectangle {
    private Point upperLeft;
    private double width;
    private double height;

    /**
     * Constructor for Rectangle with the specified upper-left point, width, and
     * height.
     *
     * @param upperLeft the upper-left point of the rectangle
     * @param width     the width of the rectangle
     * @param height    the height of the rectangle
     */
    public Rectangle(Point upperLeft, double width, double height) {
        this.upperLeft = new Point(upperLeft.getX(), upperLeft.getY());
        this.width = width;
        this.height = height;
    }

    /**
     * Calculates and returns a list of intersection points between the rectangle
     * and the specified line. If no intersections exist, an empty list is returned.
     *
     * @param line the line to check for intersections with the rectangle
     * @return a list of intersection points
     */
    public java.util.List<Point> intersectionPoints(Line line) {
        java.util.List<Point> intersectionPoints = new java.util.ArrayList<>();

        // Create the four edges of the rectangle
        Line topEdge = new Line(upperLeft, new Point(upperLeft.getX() + width, upperLeft.getY()));
        Line bottomEdge = new Line(new Point(upperLeft.getX(), upperLeft.getY() + height),
                new Point(upperLeft.getX() + width, upperLeft.getY() + height));
        Line leftEdge = new Line(upperLeft, new Point(upperLeft.getX(), upperLeft.getY() + height));
        Line rightEdge = new Line(new Point(upperLeft.getX() + width, upperLeft.getY()),
                new Point(upperLeft.getX() + width, upperLeft.getY() + height));

        // First check any parallel intersect as those include standard
        java.util.List<Point> topInterParr = topEdge.getParallelIntersects(line);
        java.util.List<Point> bottomInterParr = bottomEdge.getParallelIntersects(line);
        java.util.List<Point> leftInterParr = leftEdge.getParallelIntersects(line);
        java.util.List<Point> rightInterParr = rightEdge.getParallelIntersects(line);
        if (topInterParr != null) {
            intersectionPoints.addAll(topInterParr);
        }
        if (bottomInterParr != null) {
            intersectionPoints.addAll(bottomInterParr);
        }
        if (leftInterParr != null) {
            intersectionPoints.addAll(leftInterParr);
        }
        if (rightInterParr != null) {
            intersectionPoints.addAll(rightInterParr);
        }
        /*
         * if it is parallel and intersect by def covered all inters, so only check
         * other type of intersect if empty
         */
        if (intersectionPoints.isEmpty()) {
            // same method of add as var, if not null add to arr:
            Point topInter = line.intersectionWith(topEdge);
            Point bottomInter = line.intersectionWith(bottomEdge);
            Point leftInter = line.intersectionWith(leftEdge);
            Point rightInter = line.intersectionWith(rightEdge);
            if (topInter != null) {
                intersectionPoints.add(topInter);
            }
            if (bottomInter != null) {
                intersectionPoints.add(bottomInter);
            }
            if (leftInter != null) {
                intersectionPoints.add(leftInter);
            }
            if (rightInter != null) {
                intersectionPoints.add(rightInter);
            }
        }
        return intersectionPoints;
    }

    /**
     * Getter for the width of the rectangle.
     *
     * @return the width of the rectangle
     */
    public double getWidth() {
        return width;
    }

    /**
     * Getter for the height of the rectangle.
     *
     * @return the height of the rectangle
     */
    public double getHeight() {
        return height;
    }

    /**
     * Getter for the upper-left corner of the rectangle, as new Point object.
     *
     * @return a new Point object representing the upper-left corner
     */
    public Point getUpperLeft() {
        return new Point(upperLeft.getX(), upperLeft.getY());
    }
}
