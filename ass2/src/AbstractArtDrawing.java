// 211721477 Omri Nahum

import biuoop.DrawSurface;
import biuoop.GUI;
import java.awt.Color;
import java.util.Random;

/**
 * The AbstractArtDrawing class provides methods to draw an abstract art
 * consisting of random lines, their midpoints, and intersections on a GUI.
 */
public class AbstractArtDrawing {

    /**
     * Draws random lines, marks their midpoints, intersections, and forms triangles
     * on a drawing surface within a GUI window.
     */
    public void drawRandomLines() {
        GUI gui = new GUI("Random lines", 400, 300);
        Line[] linesArray = new Line[10];
        DrawSurface d = gui.getDrawSurface();
        // Generate and draw 10 random lines, mark midpoints and intersections points
        for (int i = 0; i < 10; ++i) {
            //Black lines:
            d.setColor(Color.BLACK);
            linesArray[i] = generateRandomLine();
            drawLine(linesArray[i], d);
            //Blue midpoint:
            d.setColor(Color.BLUE);
            Point midPoint = linesArray[i].middle();
            d.fillCircle((int) midPoint.getX(), (int) midPoint.getY(), 3);
            //Red intersections points:
            d.setColor(Color.RED);
            drawIntPoints(linesArray, d, i);
        }
        // Draw green triangles formed by the intersections of the lines
        d.setColor(Color.GREEN);
        drawTriangles(linesArray, d);
        gui.show(d);
    }

    /**
     * Generates a random line within the dimensions of the GUI window.
     *
     * @return A Line object with random start and end points.
     */
    public Line generateRandomLine() {
        Random rand = new Random();
        int x1 = rand.nextInt(400) + 1;
        int y1 = rand.nextInt(300) + 1;
        int x2 = rand.nextInt(400) + 1;
        int y2 = rand.nextInt(300) + 1;
        return new Line(x1, y1, x2, y2);
    }

    /**
     * Draws a given line on the specified drawing surface.
     *
     * @param line The Line object to be drawn.
     * @param d    The drawing surface.
     */
    public void drawLine(Line line, DrawSurface d) {
        d.drawLine((int) line.start().getX(), (int) line.start().getY(),
                (int) line.end().getX(), (int) line.end().getY());
    }

    /**
     * Draws triangles formed by intersecting lines from the provided array on the given drawing surface.
     * It checks combinations of three lines to see if they form a triangle and then draws the triangle if they do.
     *
     * @param linesArray An array of Line objects to be checked for forming triangles.
     * @param d          The DrawSurface object on which the triangles will be drawn.
     */
    public void drawTriangles(Line[] linesArray, DrawSurface d) {
        //Going through all the conjunctions of three lines
        for (int i = 0; i < 8; ++i) {
            for (int j = i + 1; j < 9; ++j) {
                for (int k = j + 1; k < 10; ++k) {
                    // Check if the three lines form a triangle
                    if (linesArray[i].isTriangle(linesArray[j], linesArray[k])) {
                        // Draw the triangle
                        Point p1 = linesArray[i].intersectionWith(linesArray[j]);
                        Point p2 = linesArray[i].intersectionWith(linesArray[k]);
                        Point p3 = linesArray[k].intersectionWith(linesArray[j]);
                        d.drawLine((int) p1.getX(), (int) p1.getY(), (int) p2.getX(), (int) p2.getY());
                        d.drawLine((int) p1.getX(), (int) p1.getY(), (int) p3.getX(), (int) p3.getY());
                        d.drawLine((int) p3.getX(), (int) p3.getY(), (int) p2.getX(), (int) p2.getY());
                    }
                }
            }
        }
    }

    /**
     * Draws intersection points of the given line with all previous lines in the array on the drawing surface.
     * Intersection points are marked as small filled circles.
     *
     * @param linesArray An array of Line objects to check for intersections.
     * @param d          The DrawSurface object on which the intersection points will be drawn.
     * @param i          The index of the current line in the linesArray being checked for intersections.
     */
    public void drawIntPoints(Line[] linesArray, DrawSurface d, int i) {
        // Loop through all lines before the current line and checking for intersection points
        for (int j = i - 1; j >= 0; j--) {
            Point intPoint = linesArray[i].intersectionWith(linesArray[j]);
            //Draw the intersection points
            if (intPoint != null) {
                d.fillCircle((int) intPoint.getX(), (int) intPoint.getY(), 3);
            }
        }
    }

    /**
     * The main method to execute the drawing of random circles.
     *
     * @param args Command-line arguments .
     */
    public static void main(String[] args) {
        AbstractArtDrawing draw = new AbstractArtDrawing();
        draw.drawRandomLines(); // Call the method to draw random circles
    }
}

