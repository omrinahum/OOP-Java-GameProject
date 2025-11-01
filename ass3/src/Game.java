//211721477 Omri Nahum

import biuoop.DrawSurface;
import biuoop.GUI;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents the game, which contains the game environment and sprite collection.
 */
public class Game {
    static final double SCREEN_WIDTH = 800;    // The width of the game screen
    static final double SCREEN_HEIGHT = 600;   // The height of the game screen
    static final double BOUND_WIDTH = 10;      // The Width of the side bound blocks
    static final double BOUND_HEIGHT = 10;      // The Height of the top and bottom bound blocks
    static final double BLOCK_WIDTH = 50;      // The default width of blocks in the game
    static final double BLOCK_HEIGHT = 20;     // The default height of blocks in the game
    static final double BALL_SPEED = 6;        // The default speed of balls in the game
    static final double FIRST_BLOCK_X = 740;   // The X coordinate of the first block in the row
    static final double FIRST_ROW_Y = 150;     // The Y coordinate of the first blocks row

    private SpriteCollection sprites;      // Collection of sprites present in the game
    private GameEnvironment environment;   // The environment containing collidables and collision rules


    /**
     * Default constructor. Initializes an empty sprite collection and game environment.
     */
    public Game() {
        this.sprites = new SpriteCollection();
        this.environment = new GameEnvironment();
    }

    /**
     * Constructor with initial sprite collection and game environment.
     *
     * @param sprites     The initial sprite collection.
     * @param environment The initial game environment.
     */
    public Game(SpriteCollection sprites, GameEnvironment environment) {
        this.sprites = sprites;
        this.environment = environment;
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
     * Initializes a new game by creating the blocks, ball, and paddle, and adding them to the game.
     */
    public void initialize() {
        // Create boundary blocks
        Block leftB = new Block(new Point(0, 0), BOUND_WIDTH, SCREEN_HEIGHT, Color.GRAY);
        Block rightB = new Block(new Point(SCREEN_WIDTH - BOUND_WIDTH, 0),
                BOUND_WIDTH, SCREEN_HEIGHT, Color.GRAY);
        Block upperB = new Block(new Point(0, 0), SCREEN_WIDTH, BOUND_HEIGHT, Color.GRAY);
        Block lowerB = new Block(new Point(0, SCREEN_HEIGHT - BOUND_HEIGHT),
                SCREEN_WIDTH, BOUND_HEIGHT, Color.GRAY);
        leftB.addToGame(this);
        rightB.addToGame(this);
        upperB.addToGame(this);
        lowerB.addToGame(this);
        // Create game blocks
        for (Block block : genBlocks()) {
            block.addToGame(this);
        }
        Ball ball1 = new Ball(new Point(400, 500), 3, Color.WHITE, this.environment);
        Ball ball2 = new Ball(new Point(400, 500), 3, Color.WHITE, this.environment);
        ball1.setVelocity(Velocity.fromAngleAndSpeed(310, BALL_SPEED));
        ball2.setVelocity(Velocity.fromAngleAndSpeed(30, BALL_SPEED));
        this.environment.addBall(ball1);
        this.environment.addBall(ball2);
        ball1.addToGame(this);
        ball2.addToGame(this);
    }

    /**
     * Generates the blocks for the game and returns them as a list.
     *
     * @return A list of blocks.
     */
    public List<Block> genBlocks() {
        List<Block> blocks = new ArrayList<>();
        for (int i = 0; i < 12; i++) {
            Block block = new Block(new Point(FIRST_BLOCK_X - BLOCK_WIDTH * i, 150), BLOCK_WIDTH,
                    BLOCK_HEIGHT, Color.GRAY);
            blocks.add(block);
        }
        for (int i = 0; i < 11; i++) {
            Block block = new Block(new Point(FIRST_BLOCK_X - BLOCK_WIDTH * i, FIRST_ROW_Y + BLOCK_HEIGHT),
                    BLOCK_WIDTH, BLOCK_HEIGHT, Color.RED);
            blocks.add(block);
        }
        for (int i = 0; i < 10; i++) {
            Block block = new Block(new Point(FIRST_BLOCK_X - BLOCK_WIDTH * i, FIRST_ROW_Y + 2 * BLOCK_HEIGHT),
                    BLOCK_WIDTH, BLOCK_HEIGHT, Color.YELLOW);
            blocks.add(block);
        }
        for (int i = 0; i < 9; i++) {
            Block block = new Block(new Point(FIRST_BLOCK_X - BLOCK_WIDTH * i, FIRST_ROW_Y + 3 * BLOCK_HEIGHT),
                    BLOCK_WIDTH, BLOCK_HEIGHT, Color.BLUE);
            blocks.add(block);
        }
        for (int i = 0; i < 8; i++) {
            Block block = new Block(new Point(FIRST_BLOCK_X - BLOCK_WIDTH * i, FIRST_ROW_Y + 4 * BLOCK_HEIGHT),
                    BLOCK_WIDTH, BLOCK_HEIGHT, Color.PINK);
            blocks.add(block);
        }
        for (int i = 0; i < 7; i++) {
            Block block = new Block(new Point(FIRST_BLOCK_X - BLOCK_WIDTH * i, FIRST_ROW_Y + 5 * BLOCK_HEIGHT),
                    BLOCK_WIDTH, BLOCK_HEIGHT, Color.GREEN);
            blocks.add(block);
        }
        return blocks;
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
        while (true) {
            long startTime = System.currentTimeMillis(); // timing
            // Draw the background and the sprites
            DrawSurface d = gui.getDrawSurface();
            d.setColor(Color.blue);
            d.fillRectangle(0, 0, d.getWidth(), d.getHeight());
            this.sprites.drawAllOn(d);
            gui.show(d);
            this.sprites.notifyAllTimePassed();
            // timing
            long usedTime = System.currentTimeMillis() - startTime;
            long milliSecondLeftToSleep = millisecondsPerFrame - usedTime;
            if (milliSecondLeftToSleep > 0) {
                sleeper.sleepFor(milliSecondLeftToSleep);
            }
        }
    }
}
