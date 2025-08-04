package shapes.primitives;

import shapes.composites.Rectangle;

import java.util.Random;

/**
 * Line class: Represents a line segment on a graph.
 * Has methods: get length of the line, get middle/start/end point of the line,
 * check if the line intersects with up to 2 other lines, get the intersection
 * point, and check if another line and this one are equal.
 * Static methods: generate a random line amd generate an array of random lines.
 */
public class Line {
    // start and end points of the line
    private Point start;
    private Point end;

    /**
     * Constructor for instance of Line class with given start and end points as
     * Point objects.
     *
     * @param start the starting point of the line
     * @param end   the ending point of the line
     */
    public Line(Point start, Point end) {
        /*
         * create new Point instances for the start and end points to avoid potential
         * errors if the point is changed outside of this class
         */
        this.start = new Point(start.getX(), start.getY());
        this.end = new Point(end.getX(), end.getY());
    }

    /**
     * Constructor for instance of Line class with given x and y coordinates.
     *
     * @param x1 the x-coordinate of the starting point
     * @param y1 the y-coordinate of the starting point
     * @param x2 the x-coordinate of the ending point
     * @param y2 the y-coordinate of the ending point
     */
    public Line(double x1, double y1, double x2, double y2) {
        // create and assign Point instances to the start and end points
        this.start = new Point(x1, y1);
        this.end = new Point(x2, y2);
    }

    /**
     * Generate a random line in the bounds of the width and height.
     *
     * @param width  the width of the bounds
     * @param height the height of the bounds
     *
     * @return a random line
     */
    public static Line generateRandomLine(final int width, final int height) {
        // first generate the x and y values randomly
        Random rand = new Random();
        int x1 = rand.nextInt(width) + 1;
        int y1 = rand.nextInt(height) + 1;
        int x2 = rand.nextInt(width) + 1;
        int y2 = rand.nextInt(height) + 1;
        // create a new line with the random values and return it
        Line randomLine = new Line(x1, y1, x2, y2);
        return randomLine;
    }

    /**
     * Generates an array of the given size of Line objects and returns that array.
     *
     * @param numLines the number of lines to generate
     * @param width    the width bound
     * @param height   the height bound
     * @return an array of Line objects
     */
    public static Line[] generateLinesArr(final int numLines, final int width, final int height) {
        Line[] tempLines = new Line[numLines];
        for (int i = 0; i < numLines; i++) {
            tempLines[i] = Line.generateRandomLine(width, height);
        }
        return tempLines;
    }

    /**
     * Calculates and returns the length of the line using distance of beginning and
     * end Points.
     *
     * @return the length of the line as double
     */
    public double length() {
        double length = start.distance(end);
        return length;
    }

    /**
     * Calculates and returns the middle point of the line by averaging x's and y's
     * independently.
     *
     * @return the middle point of the line as Point object
     */
    public Point middle() {
        // calculate the halfway point of the x's alone and the y's alone
        double x = (start.getX() + end.getX()) / 2;
        double y = (start.getY() + end.getY()) / 2;
        // create a new point with the calculated values and return it
        Point midPoint = new Point(x, y);
        return midPoint;
    }

    /**
     * Returns the start point of the line as new object.
     *
     * @return the start point of the line as Point object
     */
    public Point start() {
        // return new instance of Point at start location (for data protection)
        Point startPoint = new Point(start.getX(), start.getY());
        return startPoint;
    }

    /**
     * Returns the end point of the line as new object.
     *
     * @return the end point of the line as Point object
     */
    public Point end() {
        // return new instance of Point at end location (for data protection)
        Point endPoint = new Point(end.getX(), end.getY());
        return endPoint;
    }

    /**
     * Checks if this line intersects with one other line.
     *
     * @param other the other line to check intersection with
     * @return true if the lines intersect, false otherwise
     */
    public boolean isIntersecting(Line other) {
        // utilize the intersectionWith method to check if the lines intersect
        Point intersection = intersectionWith(other);
        // if the intersection point is not null, the lines intersect
        return intersection != null;
    }

    /**
     * Gets the x-intercept of the line using the start point and slope.
     *
     * @return the x-intercept of the line as double
     */
    private double getXIntercept() {
        // since y=mx+b, b=y-mx when we know the slope and a point, so calculate b
        double xIntercept = start.getY() - getSlope() * start.getX();
        return xIntercept;
    }

    /**
     * Checks if a point is on the line segment by summing distances.
     *
     * @param point the point to check if it's on the line segment
     * @return true if the point is on the line segment, false otherwise
     */
    private boolean isOnLine(Point point) {
        /*
         * check if the point is on the line segment by summing distances and if equal
         * to length it must be on line segment
         */
        double pointLengthSum = point.distance(start) + point.distance(end);
        boolean isOnLine = Point.doubleEquals(pointLengthSum, length());
        return isOnLine;
    }

    /**
     * Gets the slope of this line using difference in y divided by difference in x.
     *
     * @return the slope of the line
     */
    private double getSlope() {
        double slope;
        /*
         * note: irrelevant which point comes first, will get the same slope
         * using rise over run formula get slope of the line segment (y2-y1)/(x2-x1)
         */
        if (end.getX() == start.getX()) {
            // if the x's are equal, the slope is undefined (vertical line)
            return Double.POSITIVE_INFINITY;
        }
        slope = (end.getY() - start.getY()) / (end.getX() - start.getX());
        return slope;
    }

    /**
     * Checks if this line intersects with two other lines.
     *
     * @param other1 the first line to check intersection with
     * @param other2 the second line to check intersection with
     * @return true if this line intersects with both lines, false otherwise
     */
    public boolean isIntersecting(Line other1, Line other2) {
        boolean interectsBoth = isIntersecting(other1) && isIntersecting(other2);
        return interectsBoth;
    }

    /**
     * Returns the intersection point if the lines intersect,
     * and null otherwise.
     *
     * @param other the other line to check intersection with
     * @return the intersection point as a Point object, or null if no intersection
     */
    public Point intersectionWith(Line other) {
        // find the 2 slopes rise/run
        double thisSlope = getSlope();
        double otherSlope = other.getSlope();

        if (thisSlope == Double.POSITIVE_INFINITY && otherSlope == Double.POSITIVE_INFINITY) {
            // if both slopes are infinite, the lines are vertical and parallel
            // check if they are on the same line segment
            if (Point.doubleEquals(start.getX(), other.start.getX())) {
                // check if the y's are equal - only returning value if they have a single
                // common point
                if (Point.doubleEquals(start.getY(), other.start.getY())
                        || Point.doubleEquals(end.getY(), other.end.getY())) {
                    return start;
                }
            }
            return null;
        }
        // first if first slope is infinite
        if (thisSlope == Double.POSITIVE_INFINITY) {
            double vertX = start.getX();
            double otherY = otherSlope * vertX + other.getXIntercept();
            Point intersection = new Point(vertX, otherY);
            // check if the intersection point is on both line segments
            if (isOnLine(intersection) && other.isOnLine(intersection)) {
                return intersection;
            }
            // otherwise they intersect at point but it's not on both the line segments
            return null;
        }
        // now if the other slope is infinite
        if (otherSlope == Double.POSITIVE_INFINITY) {
            double vertX = other.start.getX();
            double thisY = thisSlope * vertX + this.getXIntercept();
            Point intersection = new Point(vertX, thisY);
            // check if the intersection point is on both line segments
            if (isOnLine(intersection) && other.isOnLine(intersection)) {
                return intersection;
            }
            // otherwise they intersect at point but it's not on both the line segments
            return null;
        }

        /*
         * if the slopes are equal, the lines are parallel -> gotta check if they're on
         * the same line segment and return the end that is
         */
        if (Point.doubleEquals(thisSlope, otherSlope)) {
            /*
             * since, as per instructions, if there are infinite intersection points we
             * return null, the only cases where we can return anything when they're
             * parallel
             * is if two of the end points are the same point
             * then, return the end point that is the same
             */
            if (other.start.equivPoint(end) || other.start.equivPoint(start)) {
                return other.start;
            }
            if (other.end.equivPoint(end) || other.end.equivPoint(start)) {
                return other.end;
            }
            /*
             * otherwise they're (a) parallel but not intersecting or (b) same line but
             * non-touching segments or (c) overlapping more than a single point, in any
             * of these cases, we need to return null
             */
            return null;
        }
        /*
         * now, slopes are not equal:
         * if the slopes are not equal, the infinite lines must intersect eventually
         * use y=mx+b to find the intersection points
         * check if the intersection point is within the line segments
         * return the point if they are, null otherwise
         */
        double thisXIntercept = getXIntercept();
        double otherXIntercept = other.getXIntercept();
        // using y=mx+b for both equations and solving for x, we get x=(b2-b1)/(m1-m2)
        double x = (otherXIntercept - thisXIntercept) / (thisSlope - otherSlope);
        // now that x is a value, we can just solve for y in either equation
        double y = thisSlope * x + thisXIntercept;
        // create a point out of the intersection
        Point intersection = new Point(x, y);
        // check if the intersection point is on both line segments
        if (isOnLine(intersection) && other.isOnLine(intersection)) {
            return intersection;
        }
        // otherwise they intersect at point but it's not on both the line segments
        return null;
    }

    /**
     * Finds the intersection points if this line and the other line are parallel.
     * Returns all the int points on both lines or null if no intersection.
     * Different than intersectionWith method as that will return null if more than
     * one interct because of parallel.
     *
     * @param other the other line to check for parallel intersection
     * @return an array of intersection points, or null if no intersections
     */
    public java.util.List<Point> getParallelIntersects(Line other) {
        // get the slopes of both lines
        double thisSlope = getSlope();
        double otherSlope = other.getSlope();
        // get the x intercepts of both lines
        double thisXIntercept = getXIntercept();
        double otherXIntercept = other.getXIntercept();
        java.util.List<Point> intersectionPoints = new java.util.ArrayList<>();
        /*
         * if the slopes are equal, the lines are parallel and on the same line segment
         * (aka same x-intercept), return all the points that are on both lines
         */
        if (Point.doubleEquals(thisSlope, otherSlope)
                && Point.doubleEquals(thisXIntercept, otherXIntercept)) {
            /*
             * now, check if the other start or end points are on this line (aka the
             * segments intersect), and loop over every x and add that point to array
             */
            if (isOnLine(other.start) || isOnLine(other.end)) {
                for (int i = (int) start.getX(); i <= end.getX(); i++) {
                    // create point at relevant x, check if's on other line, and add to list
                    Point point = new Point(i, thisSlope * i + thisXIntercept);
                    if (other.isOnLine(point)) {
                        intersectionPoints.add(point);
                    }
                }
                return intersectionPoints;
            }

            return null;
        }
        return null;
    }

    /**
     * Checks if this line is equal to another line.
     *
     * @param other the other line to compare with
     * @return true if the lines are equal, false otherwise
     */
    public boolean equivLine(Line other) {
        // first check if the start and end points are the same
        boolean isEqualSTS = start.equivPoint(other.start()) && end.equivPoint(other.end());
        // then check if the start and end points are equiv but swapped
        boolean isEqualSTE = start.equivPoint(other.end()) && end.equivPoint(other.start());
        return isEqualSTS || isEqualSTE;
    }

    /**
     * Finds the closest intersection point to the start of the line with the given
     * rectangle.
     *
     * @param rect the rectangle to check for intersection
     * @return the closest intersection point to the start of the line, or null if
     *         no intersection
     */
    public Point closestIntersectionToStartOfLine(Rectangle rect) {
        // call rectangle intersectionPoints method to get all the intersection points
        java.util.List<Point> intersectionPoints = rect.intersectionPoints(this);
        // if there are no intersection points, return null
        if (intersectionPoints == null || intersectionPoints.isEmpty()) {
            return null;
        }
        Point closestPoint = intersectionPoints.get(0);
        for (Point point : intersectionPoints) {
            // check if the distance from the start of the line to the current point is less
            // than the distance to the closest point
            if (start.distance(point) < start.distance(closestPoint)) {
                closestPoint = point;
            }
        }
        // return the closest intersection point as new point
        return new Point(closestPoint.getX(), closestPoint.getY());
    }
}