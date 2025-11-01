// 211721477 Omri Nahum

import biuoop.DrawSurface;
import biuoop.GUI;
import java.awt.Color;
import java.util.Random;

/**
 * The MultipleFramesBouncingBallsAnimation class provides methods to generate random
 * Ball objects and to draw an animation of multiple bouncing balls within specified boundaries.
 */
public class MultipleFramesBouncingBallsAnimation {
    // Default width and height for the gray and yellow rectangles
    static final int GRAY_REC_X1 = 50;
    static final int GRAY_REC_Y1 = 50;
    static final int GRAY_REC_X2 = 500;
    static final int GRAY_REC_Y2 = 500;
    static final int YELLOW_REC_X1 = 450;
    static final int YELLOW_REC_Y1 = 450;
    static final int YELLOW_REC_X2 = 600;
    static final int YELLOW_REC_Y2 = 600;

    /**
     * Generates a random Ball object with the specified parameters.
     *
     * @param x        The x-coordinate of the center of the ball.
     * @param y        The y-coordinate of the center of the ball.
     * @param size     The size of the ball.
     * @param speedPar A parameter to adjust the speed of the ball.
     * @return A randomly generated Ball object.
     */
    public static Ball randBall(double x, double y, int size, double speedPar) {
        Random rand = new Random();
        // Generate a random angle for the ball's initial velocity
        double angle = rand.nextDouble() * 360;
        // Calculate speed based on ball size
        double speed = MultipleBouncingBallsAnimation.calculateSpeed(size, speedPar);
        // Generate random RGB values for color
        int red = rand.nextInt(255);
        int green = rand.nextInt(255);
        int blue = rand.nextInt(255);
        Color color = new Color(red, green, blue);
        // Create Ball object with random location, speed, and color
        Ball ball = new Ball(new Point(x, y), size, color);
        Velocity vel = Velocity.fromAngleAndSpeed(angle, speed);
        ball.setVelocity(vel);

        return ball;
    }

    /**
     * Draws the animation of multiple bouncing balls.
     *
     * @param balls An array of Ball objects representing the bouncing balls.
     */
    static void drawAnimation(Ball[] balls) {
        GUI gui = new GUI("MultipleBouncingBallsAnimation", Ball.DEFAULT_WIDTH, Ball.DEFAULT_HEIGHT);
        biuoop.Sleeper sleeper = new biuoop.Sleeper();
        while (true) {
            DrawSurface d = gui.getDrawSurface();
            // Draw the gray rectangle
            d.setColor(Color.GRAY);
            d.fillRectangle(GRAY_REC_X1, GRAY_REC_Y1, GRAY_REC_X2 - GRAY_REC_X1, GRAY_REC_Y2 - GRAY_REC_Y1);
            // Move and draw the first half of the balls
            for (int i = 0; i < balls.length / 2; i++) {
                balls[i].moveOneStep();
                balls[i].drawOn(d);
            }
            // Draw the yellow rectangle
            d.setColor(Color.YELLOW);
            d.fillRectangle(YELLOW_REC_X1, YELLOW_REC_Y1, YELLOW_REC_X2 - YELLOW_REC_X1,
                    YELLOW_REC_Y2 - YELLOW_REC_Y1);
            // Move and draw the second half of the balls
            for (int i = balls.length / 2; i < balls.length; i++) {
                balls[i].moveOneStepNoRect();
                balls[i].drawOn(d);
            }
            gui.show(d);
            sleeper.sleepFor(50); // wait for 50 milliseconds.
        }
    }

    /**
     * Checks if the given size is valid within the specified bound of if its non-positive.
     * If so it prints "Invalid Input" and exits the program.
     *
     * @param size  The size to check.
     * @param bound The maximum allowed bound.
     */
    public static void isSizeValid(int size, int bound) {
        // Check if the size is greater than or equal to the bound or less than or equal to zero
        if (size >= bound || size <= 0) {
            System.out.println("Invalid Input");
            // Exit the program
            System.exit(1);
        }
    }


    /**
     * The main method to start the animation with multiple bouncing balls.
     *
     * @param args Command-line arguments specifying the sizes of the balls.
     */
    public static void main(String[] args) {
        // Check if the input is valid
        if (args.length == 0 || args.length % 2 != 0) {
            System.out.println("Invalid Input");
            System.exit(1);
        }
        Ball[] balls = new Ball[args.length];
        // Initialize variables for randomization
        Random rand = new Random();
        double x = 0;
        double y = 0;
        // Set a random parameter that defines the ratio between the size of the balls and their speed.
        double speedPar = (rand.nextDouble() * 100) + 200;
        try {
            // Generate balls with random locations  within the boundaries of the grey rectangle.
            for (int i = 0; i < args.length / 2; i++) {
                int size = Integer.parseInt(args[i]);
                // Checking if the size given is too big to fit gray rectangle
                isSizeValid(size, (GRAY_REC_Y2 - GRAY_REC_Y1) / 2);
                x = (rand.nextDouble() * ((GRAY_REC_X2 - GRAY_REC_X1) - 2 * size)) + (GRAY_REC_X1 + size);
                y = (rand.nextDouble() * ((GRAY_REC_Y2 - GRAY_REC_Y1) - 2 * size)) + (GRAY_REC_Y1 + size);
                balls[i] = randBall(x, y, size, speedPar);
                balls[i].setBounds(GRAY_REC_X1, GRAY_REC_Y1, GRAY_REC_X2, GRAY_REC_Y2);
            }
            // Generate balls with random locations outside the first half of the drawing area
            for (int i = args.length / 2; i < args.length; i++) {
                int size = Integer.parseInt(args[i]);
                /*
                 * Checking if the size given is too big to fit the biggest space outside the rectangles -
                 * which is the right gap between the gray rectangle and the GUI bounds.
                 */
                isSizeValid(size, (Ball.DEFAULT_WIDTH - GRAY_REC_X2) / 2);
                // Ensure that the generated ball is not inside the specified rectangles
                do {
                    x = rand.nextDouble() * (Ball.DEFAULT_WIDTH - 2 * size) + size;
                    y = rand.nextDouble() * (Ball.DEFAULT_HEIGHT - 2 * size) + size;
                } while (Ball.isInsideRect(x, y, GRAY_REC_X1, GRAY_REC_Y1, GRAY_REC_X2, GRAY_REC_Y2, size)
                        || Ball.isInsideRect(x, y, YELLOW_REC_X1, YELLOW_REC_Y1, YELLOW_REC_X2, YELLOW_REC_Y2, size));
                balls[i] = randBall(x, y, size, speedPar);
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid Input");
            System.exit(1);
        }

        // Start the animation with the generated balls
        drawAnimation(balls);
    }
}