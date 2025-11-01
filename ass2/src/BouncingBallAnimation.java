// 211721477 Omri Nahum

import biuoop.DrawSurface;
import biuoop.GUI;

/**
 * The BouncingBallAnimation class provides the main method to start
 * the animation of a single bouncing ball.
 */
public class BouncingBallAnimation {

    /**
     * Draws the animation of a bouncing ball starting from a given point with a specified velocity.
     *
     * @param start The starting point of the ball.
     * @param dx    The velocity of the ball in the x direction.
     * @param dy    The velocity of the ball in the y direction.
     */
    private static void drawAnimation(Point start, double dx, double dy) {
        // Create a GUI window
        GUI gui = new GUI("title", 800, 600);
        biuoop.Sleeper sleeper = new biuoop.Sleeper();
        // Create a ball at the starting point
        Ball ball = new Ball(new Point(start.getX(), start.getY()), 30, java.awt.Color.BLACK);
        ball.setVelocity(dx, dy);
        // Animation loop
        while (true) {
            ball.moveOneStep();
            DrawSurface d = gui.getDrawSurface();
            ball.drawOn(d);
            gui.show(d);
            sleeper.sleepFor(50);
        }
    }

    /**
     * The main method to start the bouncing ball animation.
     *
     * @param args Command-line arguments where:
     *             args[0] is the initial x-coordinate of the ball,
     *             args[1] is the initial y-coordinate of the ball,
     *             args[2] is the x-velocity of the ball,
     *             args[3] is the y-velocity of the ball.
     */
    public static void main(String[] args) {
        // Check if the number of arguments is exactly 4
        if (args.length != 4) {
            System.out.println("Invalid Input");
            System.exit(1);
        }
        try {
            // Parse command-line arguments to get the initial position and velocity of the ball
            int x = Integer.parseInt(args[0]);
            int y = Integer.parseInt(args[1]);
            //Check that the given coordinates are within the gui bounds
            if (x < 0 || y < 0 || x > Ball.DEFAULT_WIDTH || y > Ball.DEFAULT_HEIGHT) {
                System.out.println("Invalid Input");
                System.exit(1);
            }
            int dx = Integer.parseInt(args[2]);
            int dy = Integer.parseInt(args[3]);
            drawAnimation(new Point(x, y), dx, dy);
        } catch (NumberFormatException e) {
            System.out.println("Invalid Input");
            System.exit(1);
        }
    }
}