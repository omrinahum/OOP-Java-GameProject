//211721477 Omri Nahum
package Game;

import Collidables.Block;
import Collidables.Collidable;
import Collidables.Paddle;
import Geometry.Point;
import Geometry.Rectangle;
import Hit.BallRemover;
import Hit.BlockRemover;
import Hit.Counter;
import Sprites.Ball;
import Sprites.Sprite;
import Sprites.Velocity;
import Sprites.SpriteCollection;
import Sprites.ScoreTrackingListener;
import Sprites.ScoreIndicator;
import biuoop.DrawSurface;
import biuoop.GUI;

import java.awt.Color;

/**
 * Represents the game, which contains the game environment and sprite collection.
 */
public class Game {
    static final double SCREEN_WIDTH = 800;    // The width of the game screen
    static final double SCREEN_HEIGHT = 600;   // The height of the game screen
    static final double BOUND_WIDTH = 15;      // The Width of the side bound blocks
    static final double BOUND_HEIGHT = 15;      // The Height of the top and bottom bound blocks
    static final double BLOCK_WIDTH = 50;      // The default width of blocks in the game
    static final double BLOCK_HEIGHT = 20;     // The default height of blocks in the game
    static final double BALL_SPEED = 4;        // The default speed of balls in the game
    static final double FIRST_BLOCK_X = 735;   // The X coordinate of the first block in the row
    static final double FIRST_ROW_Y = 150;     // The Y coordinate of the first blocks row

    private SpriteCollection sprites;      // Collection of sprites present in the game
    private GameEnvironment environment;   // The environment containing collidables and collision rules
    private Counter remainingBlocks;
    private Counter remainingBalls;
    private Counter score;

    /**
     * Default constructor. Initializes an empty sprite collection and game environment.
     */
    public Game() {
        this.sprites = new SpriteCollection();
        this.environment = new GameEnvironment();
        this.remainingBlocks = new Counter();
        this.remainingBalls = new Counter();
        this.score = new Counter();
    }

    /**
     * Returns the Game.GameEnvironment associated with the current game.
     *
     * @return The Game.GameEnvironment object containing the game environment details.
     */
    public GameEnvironment getGameEnvironment() {
        return this.environment;
    }

    /**
     * Adds the given collidable to the environment.
     *
     * @param c The collidable to add.
     */
    public void addCollidable(Collidable c) {
        this.environment.addCollidable(c);
    }

    /**
     * Adds the given sprite to the game.
     *
     * @param s The sprite to add.
     */
    public void addSprite(Sprite s) {
        this.sprites.addSprite(s);
    }

    /**
     * Initializes the game by creating boundary blocks, game blocks, and game balls,
     * and adding necessary listeners and indicators.
     */
    public void initialize() {
        // Create boundary blocks
        BallRemover ballR = new BallRemover(this, this.remainingBalls);
        genBounds(ballR);
        BlockRemover blockR = new BlockRemover(this, this.remainingBlocks);
        ScoreTrackingListener scoreTrack = new ScoreTrackingListener(this.score);
        ScoreIndicator scorePrint = new ScoreIndicator(this.score);
        this.addSprite(scorePrint);
        // Create game blocks
        genBlocks(blockR, scoreTrack);
        // Create game balls
        genBalls();
    }

    /**
     * Generates boundary blocks for the game and sets up their properties.
     * Adds the blocks to the game and attaches the Hit.BallRemover listener to the lower boundary.
     *
     * @param ballR The Hit.BallRemover listener to be added to the lower boundary block.
     */
    public void genBounds(BallRemover ballR) {
        // Create the score display block
        Block scoreB = new Block(new Point(0, 0), SCREEN_WIDTH, BOUND_HEIGHT, Color.WHITE);
        // Create all the bounds blocks
        Block leftB = new Block(new Point(0, 0), BOUND_WIDTH, SCREEN_HEIGHT, Color.GRAY);
        Block rightB = new Block(new Point(SCREEN_WIDTH - BOUND_WIDTH, 0),
                BOUND_WIDTH, SCREEN_HEIGHT, Color.GRAY);
        Block upperB = new Block(new Point(0, BOUND_HEIGHT), SCREEN_WIDTH, BOUND_HEIGHT, Color.GRAY);
        Block lowerB = new Block(new Point(0, SCREEN_HEIGHT - 1),
                SCREEN_WIDTH, BOUND_HEIGHT, Color.darkGray);
        // Add the blocks to the game
        leftB.addToGame(this);
        rightB.addToGame(this);
        upperB.addToGame(this);
        lowerB.addToGame(this);
        scoreB.addToGame(this);
        // Attach the Hit.BallRemover listener to the lower boundary block
        lowerB.addHitListener(ballR);
    }

    /**
     * Generates and initializes the game balls with their properties.
     * Sets their initial positions, colors, velocities, and adds them to the game.
     */
    public void genBalls() {
        // Create three balls at the same initial position with the same color
        Ball ball1 = new Ball(new Point(400, 500), 3, Color.WHITE, this.environment);
        Ball ball2 = new Ball(new Point(400, 500), 3, Color.WHITE, this.environment);
        Ball ball3 = new Ball(new Point(400, 500), 3, Color.WHITE, this.environment);
        ball1.setVelocity(Velocity.fromAngleAndSpeed(310, BALL_SPEED));
        ball2.setVelocity(Velocity.fromAngleAndSpeed(30, BALL_SPEED));
        ball3.setVelocity(Velocity.fromAngleAndSpeed(50, BALL_SPEED));
        // Add the balls to the environment
        this.environment.addBall(ball1);
        this.environment.addBall(ball2);
        this.environment.addBall(ball3);
        // Add the balls to the game and update the count of remaining balls
        ball1.addToGame(this);
        this.remainingBalls.increase(1);
        ball2.addToGame(this);
        this.remainingBalls.increase(1);
        ball3.addToGame(this);
        this.remainingBalls.increase(1);
    }

    /**
     * Generates and initializes the game blocks with their properties.
     * Adds hit listeners for block removal and score tracking.
     *
     * @param blockR     The block remover listener.
     * @param scoreTrack The score tracking listener.
     */
    public void genBlocks(BlockRemover blockR, ScoreTrackingListener scoreTrack) {
        // Create and initialize each row of blocks
        for (int i = 0; i < 12; i++) {
            Block block = new Block(new Point(FIRST_BLOCK_X - BLOCK_WIDTH * i, 150), BLOCK_WIDTH,
                    BLOCK_HEIGHT, Color.CYAN);
            block.addHitListener(blockR);
            block.addHitListener(scoreTrack);

            block.addToGame(this);
            remainingBlocks.increase(1);
        }
        for (int i = 0; i < 11; i++) {
            Block block = new Block(new Point(FIRST_BLOCK_X - BLOCK_WIDTH * i, FIRST_ROW_Y + BLOCK_HEIGHT),
                    BLOCK_WIDTH, BLOCK_HEIGHT, Color.blue);
            block.addHitListener(blockR);
            block.addHitListener(scoreTrack);
            block.addToGame(this);
            remainingBlocks.increase(1);
        }

        for (int i = 0; i < 10; i++) {
            Block block = new Block(new Point(FIRST_BLOCK_X - BLOCK_WIDTH * i, FIRST_ROW_Y + 2 * BLOCK_HEIGHT),
                    BLOCK_WIDTH, BLOCK_HEIGHT, Color.PINK);
            block.addHitListener(blockR);
            block.addHitListener(scoreTrack);
            block.addToGame(this);
            remainingBlocks.increase(1);
        }
        for (int i = 0; i < 9; i++) {
            Block block = new Block(new Point(FIRST_BLOCK_X - BLOCK_WIDTH * i, FIRST_ROW_Y + 3 * BLOCK_HEIGHT),
                    BLOCK_WIDTH, BLOCK_HEIGHT, Color.WHITE);
            block.addHitListener(blockR);
            block.addHitListener(scoreTrack);
            block.addToGame(this);
            remainingBlocks.increase(1);
        }
        for (int i = 0; i < 8; i++) {
            Block block = new Block(new Point(FIRST_BLOCK_X - BLOCK_WIDTH * i, FIRST_ROW_Y + 4 * BLOCK_HEIGHT),
                    BLOCK_WIDTH, BLOCK_HEIGHT, Color.RED);
            block.addHitListener(blockR);
            block.addHitListener(scoreTrack);
            block.addToGame(this);
            remainingBlocks.increase(1);
        }
        for (int i = 0; i < 7; i++) {
            Block block = new Block(new Point(FIRST_BLOCK_X - BLOCK_WIDTH * i, FIRST_ROW_Y + 5 * BLOCK_HEIGHT),
                    BLOCK_WIDTH, BLOCK_HEIGHT, Color.ORANGE);
            block.addHitListener(blockR);
            block.addHitListener(scoreTrack);
            block.addToGame(this);
            remainingBlocks.increase(1);
        }
    }

    /**
     * Runs the game by starting the animation loop.
     */
    public void run() {
        // Initialize GUI components
        GUI gui = new GUI("Arkanoid", (int) SCREEN_WIDTH, (int) SCREEN_HEIGHT);
        biuoop.KeyboardSensor keyboard = gui.getKeyboardSensor();
        biuoop.Sleeper sleeper = new biuoop.Sleeper();
        int framesPerSecond = 60;
        int millisecondsPerFrame = 1000 / framesPerSecond;
        // Create and add the paddle to the game
        Paddle paddle = new Paddle(keyboard, new Rectangle(new Point(350, 570), 100, 20),
                Color.YELLOW, SCREEN_WIDTH);
        paddle.setGameEnvironment(environment);
        paddle.addToGame(this);
        // Main game loop
        while (remainingBalls.getValue() > 0) {
            if (remainingBlocks.getValue() == 0) {
                score.increase(100);
            }
            long startTime = System.currentTimeMillis(); // timing
            // Draw the background and the sprites
            DrawSurface d = gui.getDrawSurface();
            d.setColor(Color.DARK_GRAY);
            d.fillRectangle(0, 0, d.getWidth(), d.getHeight());
            this.sprites.notifyAllTimePassed();
            this.sprites.drawAllOn(d);
            gui.show(d);
            // timing
            long usedTime = System.currentTimeMillis() - startTime;
            long milliSecondLeftToSleep = millisecondsPerFrame - usedTime;
            if (milliSecondLeftToSleep > 0) {
                sleeper.sleepFor(milliSecondLeftToSleep);
            }
        }
        gui.close();
    }

    /**
     * Removes the specified Collidables.Collidable object from the game environment.
     *
     * @param c The Collidables.Collidable to remove.
     */
    public void removeCollidable(Collidable c) {
        this.environment.removeCollidable(c);

    }

    /**
     * Removes the specified Sprites.Sprite object from the sprite collection.
     *
     * @param s The Sprites.Sprite to remove.
     */
    public void removeSprite(Sprite s) {
        this.sprites.removeSprite(s);

    }
}
