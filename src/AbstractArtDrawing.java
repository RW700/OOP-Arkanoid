import biuoop.GUI;
import biuoop.DrawSurface;

import java.awt.Color;

/**
 * AbstractArtDrawing: Generate a gui with random lines, their
 * midpoints, and their intersections, as well as highlighting
 * any triangle that may be formed.
 * Has methods: to create the line drawing: to draw lines, points, midpoints,
 * intersections, and triangles.
 */
public class AbstractArtDrawing {
    // gui relevant local variables
    private GUI gui;
    private DrawSurface d;
    // number of lines being generated and an array to hold them
    private int numLines;
    private Line[] lines;

    // size of the resulting GUI screen
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;

    /**
     * Constructor: instantiates and initializes the GUI with a specified title,
     * dimensions, as well as creates the Line objects we will need in an array.
     */
    public AbstractArtDrawing() {
        // later can add override for numLines to be variable
        this.numLines = 10;
        // create the GUI with a title and dimensions
        this.gui = new GUI("Line GUI", WIDTH, HEIGHT);
        // sets the drawing surface
        this.d = gui.getDrawSurface();
        // create the lines array of numLines size
        this.lines = new Line[numLines];
    }

    /**
     * Creates the drawing gui with lines, intersections and midpoints, as well as
     * triangles highlighted, and then shows the gui.
     */
    public void createLinesDrawing() {
        // generate the random lines onto the lines array
        lines = Line.generateLinesArr(numLines, WIDTH, HEIGHT);
        // first draw the lines from the lines array onto the drawing surface
        for (Line line : lines) {
            // draw the line in black
            drawLineByObj(line, d, Color.BLACK);
        }
        // now highlights the intersection triangles
        drawIntersectTriangles();
        // now draws dots on the intersection points themselves
        drawIntersectPoints();
        // now draws midpoints on all the lines
        drawMidpoints();
        // now shows the drawing surface on the GUI
        gui.show(d);

    }

    /**
     * Draws the midpoints of all lines in the array on the drawing surface.
     * Midpoints are drawn in blue.
     */
    public void drawMidpoints() {
        // loop over array of lines
        for (Line line : lines) {
            // draw the midpoint of each line in blue
            drawPoint(line.middle(), d, Color.BLUE);
        }
    }

    /**
     * Draws points at the intersections of all lines in the array onto the Drawing
     * Surface.
     * Intersections are drawn in red.
     */
    public void drawIntersectPoints() {
        // double for loop to get any possible intersection of 2 lines
        for (int i = 0; i < numLines; i++) {
            for (int j = i + 1; j < numLines; j++) {
                // create a Point at the intersection using Line method
                Point intersection = lines[i].intersectionWith(lines[j]);
                // if the intersection exists on the lines, draw intersection in red
                if (intersection != null) {
                    drawPoint(intersection, d, Color.RED);
                }
            }
        }

    }

    /**
     * Highlights triangles formed by intersections of lines.
     * Checks for three intersecting lines that form a triangle and draws the
     * triangle in green.
     */
    public void drawIntersectTriangles() {
        // 3D for loop to get every possible intersection of 3 lines
        for (int i = 0; i < numLines; i++) {
            for (int j = i + 1; j < numLines; j++) {
                for (int k = j + 1; k < numLines; k++) {
                    // create Point objects for each intersection i-j, ik, and j-k
                    Point intersect1 = lines[i].intersectionWith(lines[j]);
                    Point intersect2 = lines[i].intersectionWith(lines[k]);
                    Point intersect3 = lines[j].intersectionWith(lines[k]);

                    // if all 3 exist on the lines, form a triangle unless they're in a line
                    if (intersect1 != null && intersect2 != null && intersect3 != null) {
                        // Check if the points form a triangle - aka not in one straight line
                        double sumDistance = intersect1.distance(intersect3) + intersect3.distance(intersect2);
                        boolean inStraightLine = Point.doubleEquals(sumDistance, intersect1.distance(intersect2));
                        // if all 3 intersections and not in line, triangle, so draw in green
                        if (!inStraightLine) {
                            drawLineByObj(new Line(intersect1, intersect2), d, Color.GREEN);
                            drawLineByObj(new Line(intersect2, intersect3), d, Color.GREEN);
                            drawLineByObj(new Line(intersect3, intersect1), d, Color.GREEN);
                        }
                    }
                }
            }
        }
    }

    /**
     * Getter: for the array of lines in the drawing.
     *
     * @return an array of Line objects
     */
    public Line[] getLines() {
        // for data safety return a new array of lines
        Line[] newLines = new Line[numLines];
        // loop over the lines array and copy each line to the new array
        for (int i = 0; i < numLines; i++) {
            newLines[i] = new Line(lines[i].start(), lines[i].end());
        }
        return newLines;
    }

    /**
     * Draws a line on the GUI, black for standard line, green for triangle segment.
     *
     * @param toDraw the line to be drawn
     * @param d      the drawing surface to draw on
     * @param color  the color of the line
     */
    public void drawLineByObj(Line toDraw, DrawSurface d, Color color) {
        d.setColor(color);
        d.drawLine((int) toDraw.start().getX(), (int) toDraw.start().getY(), (int) toDraw.end().getX(),
                (int) toDraw.end().getY());
    }

    /**
     * Draws a point on the drawing surface with the specified color, midpoints in
     * blue and intersections in red.
     *
     * @param toDraw the point to be drawn
     * @param d      the drawing surface to draw on
     * @param color  the color of the point
     */
    public void drawPoint(Point toDraw, DrawSurface d, Color color) {
        d.setColor(color);
        d.fillCircle((int) toDraw.getX(), (int) toDraw.getY(), 3);
    }

    /**
     * The main method to run the program.
     * It creates an instance of AbstractArtDrawing and then draws our desired
     * lines, points, and intersections.
     *
     * @param args command-line arguments (not used here)
     */
    public static void main(String[] args) {
        // Create a new instance of AbstractArtDrawing class
        AbstractArtDrawing screenGui = new AbstractArtDrawing();
        // run createLinesDrawing funct which handles all of the logic to draw the scene
        screenGui.createLinesDrawing();
    }
}
