// 211721477 Omri Nahum

import biuoop.DrawSurface;
import biuoop.GUI;
import java.awt.Color;
import java.util.Random;

/**
 * The MultipleBouncingBallsAnimation class provides methods to generate random
 * Ball objects and to draw an animation of multiple bouncing balls.
 */
public class MultipleBouncingBallsAnimation {

    /**
     * Calculates the speed of a ball based on its size.
     *
     * @param size     The size of the ball.
     * @param speedPar A parameter to adjust the speed of the ball.
     * @return The calculated speed for the ball.
     */
    // Method to calculate speed based on ball size
    public static double calculateSpeed(int size, double speedPar) {
        if (size <= 50) {
            // Larger balls are slower
            return (speedPar / size);
        } else {
            // Balls above size 50 have the same slow speed
            return speedPar / 50;
        }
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
            for (int i = 0; i < balls.length; i++) {
                // Move the ball and draw it on the surface
                balls[i].moveOneStep();
                balls[i].drawOn(d);
            }
            gui.show(d);
            sleeper.sleepFor(50);
        }
    }

    /**
     * The main method to start the animation with multiple bouncing balls.
     *
     * @param args Command-line arguments specifying the sizes of the balls.
     */
    public static void main(String[] args) {
        // Check if the there are no arguments
        if (args.length == 0) {
            System.out.println("Invalid Input");
            System.exit(1);
        }
        Random rand = new Random();
        Ball[] balls = new Ball[args.length];
        // Set a random parameter that defines the ratio between the size of the balls and their speed.
        double speedPar = (rand.nextDouble() * 100) + 200;
        try {
            // Create balls with specified sizes
            for (int i = 0; i < args.length; i++) {
                int size = Integer.parseInt(args[i]);
                //Checks that the ball can fit the gui
                if (size >= 300 || size <= 0) {
                    System.out.println("Invalid Input");
                    System.exit(1);
                }
                // Randomly generate x and y coordinates within the window boundaries
                double x = rand.nextDouble() * (Ball.DEFAULT_WIDTH - 2 * size) + size;
                double y = rand.nextDouble() * (Ball.DEFAULT_HEIGHT - 2 * size) + size;
                double angle = rand.nextDouble() * 360;
                double speed = calculateSpeed(size, speedPar);
                // Generate random RGB values for color
                int red = rand.nextInt(255);
                int green = rand.nextInt(255);
                int blue = rand.nextInt(255);
                Color color = new Color(red, green, blue);
                // Create Ball object with random location, speed, and color
                balls[i] = new Ball(new Point(x, y), size, color);
                Velocity vel = Velocity.fromAngleAndSpeed(angle, speed);
                balls[i].setVelocity(vel);
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid Input");
            System.exit(1);
        }

        // Start the animation with the generated balls
        drawAnimation(balls);
    }
}



