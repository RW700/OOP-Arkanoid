package shapes.primitives;

/**
 * Point: Represents a position on a grid.
 * Has methods: distance between two points, if two points are equal, and get x
 * and y values.
 */
public class Point {
    // x and y coordinates of the point
    private double x;
    private double y;
    // floating point innacuracy comparison threshold
    static final double COMPARISON_THRESHOLD = 0.00001;

    /**
     * Constructor for an instance of the Point class.
     * Initializes a point with given x and y coordinates.
     *
     * @param x The x-coordinate of the point.
     * @param y The y-coordinate of the point.
     */
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Compares two double values to see if they are equal within a certain
     * threshold to account for floating point inaccuracy.
     *
     * @param a
     * @param b
     * @return true if the two values are equal within the threshold, false
     *         otherwise.
     */
    public static boolean doubleEquals(double a, double b) {
        boolean isDoubleEqual = Math.abs(a - b) < COMPARISON_THRESHOLD;
        return isDoubleEqual;
    }

    /**
     * Calculates distance between this point and another given point using
     * the Pythagorean Theorem.
     *
     * @param other The other point to calculate the distance to.
     * @return The distance between this point and the other point as double.
     */
    public double distance(Point other) {
        // using Pyhagorean theorem to calculate the distance
        double dx = x - other.getX();
        double dy = y - other.getY();
        double resultDist = Math.sqrt(dx * dx + dy * dy);
        return resultDist;
    }

    /**
     * Checks if this point is equalalent to another given point.
     *
     * @param other The other point to compare with.
     * @return true if the points are equal, false otherwise.
     */
    public boolean equivPoint(Point other) {
        // check if x and y values are the same within double threshold
        boolean isEqual = Point.doubleEquals(x, other.getX()) && Point.doubleEquals(y, other.getY());
        return isEqual;
    }

    /**
     * Getter for the x-coordinate.
     *
     * @return The x-coordinate as a double.
     */
    public double getX() {
        return x;
    }

    /**
     * Getter for the y-coordinate.
     *
     * @return The y-coordinate as a double.
     */
    public double getY() {
        return y;
    }
}