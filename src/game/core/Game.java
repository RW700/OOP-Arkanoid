package game.core;

import biuoop.GUI;
import biuoop.Sleeper;
import biuoop.DrawSurface;
import game.objects.Paddle;
import shapes.composites.Ball;
import game.objects.Block;
import game.collision.Collidable;
import shapes.dynamics.Velocity;
import shapes.primitives.Point;
import shapes.composites.Rectangle;
import game.objects.SpriteCollection;
import game.objects.Sprite;
import game.score.BlockRemover;
import game.score.Counter;
import game.score.BallRemover;
import game.score.ScoreTrackingListener;
import game.score.ScoreIndicator;

/**
 * The Game class represents a game environment where sprites and collidables
 * interact. It provides methods to initialize and run the game.
 */
public class Game {
    private SpriteCollection sprites;
    private GameEnvironment environment;
    private Counter blockCount;
    private Counter ballCount;
    private Counter score;

    private GUI gui;
    private Sleeper sleeper;
    private DrawSurface drawSurface;
    private biuoop.KeyboardSensor keyboardSensor;

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int FPS = 60;
    private static final float SATURATION = 0.9f;
    private static final float BRIGHTNESS = 0.9f;
    private static final int LEVEL_UP = 100;

    /**
     * Constructs a new Game object, initializing the sprite collection,
     * game environment, GUI, and sleeper.
     */
    public Game() {
        this.sprites = new SpriteCollection();
        this.environment = new GameEnvironment();
        this.gui = new GUI("Arkanoid Game", WIDTH, HEIGHT);
        this.drawSurface = this.gui.getDrawSurface();
        this.keyboardSensor = this.gui.getKeyboardSensor();
        this.sleeper = new Sleeper();
        this.blockCount = new Counter();
        this.ballCount = new Counter();
        this.score = new Counter();
    }

    /**
     * Adds a collidable object to the game environment.
     *
     * @param c the collidable object to add
     */
    public void addCollidable(Collidable c) {
        this.environment.addCollidable(c);
    }

    /**
     * Adds a sprite object to the sprite collection.
     *
     * @param s the sprite object to add
     */
    public void addSprite(Sprite s) {
        this.sprites.addSprite(s);
    }

    /**
     * Creates a collidable block with the specified position, dimensions, and
     * color.
     *
     * @param x      the x-coordinate of the block's top-left corner
     * @param y      the y-coordinate of the block's top-left corner
     * @param width  the width of the block
     * @param height the height of the block
     * @param color  the color of the block
     * @return the created collidable block
     */
    public Collidable createColBlock(int x, int y, int width, int height, java.awt.Color color) {
        Rectangle rect = new Rectangle(new Point(x, y), width, height);
        return new Block(rect, color);
    }

    /**
     * Creates a ball with the specified position, radius, and color amd set to
     * random velocity.
     *
     * @param x     the x-coordinate of the ball's center
     * @param y     the y-coordinate of the ball's center
     * @param r     the radius of the ball
     * @param color the color of the ball
     * @return the created ball
     */
    public Ball createBall(int x, int y, int r, java.awt.Color color) {
        Ball ballCreation = new Ball(x, y, r, color, this.environment);
        double randAngle = Math.random() * 360;
        while ((randAngle > 80 && randAngle < 100) || (randAngle > 260 && randAngle < 280)
                || (randAngle > 170 && randAngle < 190)) {
            randAngle = Math.random() * 360;
        }
        double randSpeed = Math.random() * 6 + 3;
        ballCreation.setVelocity(Velocity.fromAngleAndSpeed(randAngle, randSpeed));
        return ballCreation;
    }

    /**
     * Initializes the game by creating and adding blocks, balls, and paddles.
     */
    public void initialize() {
        // add borders
        // add ball remover
        BallRemover ballHitListener = new BallRemover(this, this.ballCount);

        // score Text area:
        int scoreOffset = 20;
        Collidable scoreBlock = createColBlock(0, 0, WIDTH, scoreOffset, java.awt.Color.WHITE);
        scoreBlock.addToGame(this);
        // add score indicator
        ScoreIndicator scoreIndicator = new ScoreIndicator(this.score);
        scoreIndicator.addToGame(this);


        // add borders
        int bordW = 20;
        Collidable lW = createColBlock(0, scoreOffset, bordW, HEIGHT, java.awt.Color.GRAY);
        Collidable rW = createColBlock(WIDTH - bordW, scoreOffset, bordW, HEIGHT, java.awt.Color.GRAY);
        Collidable tW = createColBlock(0, scoreOffset, WIDTH, bordW, java.awt.Color.GRAY);
        Collidable bW = createColBlock(0, (int) (HEIGHT - 0.3 * bordW), WIDTH, bordW, java.awt.Color.GRAY);
        ((Block) bW).addHitListener(ballHitListener);
        bW.addToGame(this);
        lW.addToGame(this);
        rW.addToGame(this);
        tW.addToGame(this);

        // add ball(s)
        for (int i = 0; i < 2; i++) {
            java.awt.Color randBallColor = java.awt.Color.getHSBColor((float) Math.random(), SATURATION, BRIGHTNESS);
            int radius = 10;
            int randX = (int) (Math.random() * (WIDTH - 100) + 50);
            int randY = (int) (Math.random() * (HEIGHT - 400) + 300);
            Ball ball = createBall(randX, randY, radius, randBallColor);
            this.ballCount.increase(1);
            ball.addToGame(this);
        }

        // add bock remover
        BlockRemover blockHitListener = new BlockRemover(this, this.blockCount);
        // add score tracker
        ScoreTrackingListener scoreTracker = new ScoreTrackingListener(this.score);

        // add blocks
        java.awt.Color[] color = {
                java.awt.Color.GRAY, java.awt.Color.RED,
                java.awt.Color.YELLOW, java.awt.Color.BLUE,
                java.awt.Color.PINK, java.awt.Color.GREEN };
        int y = 100;
        int x = 156;
        int width = 52;
        int height = 20;

        int rowsCap = 7; // rows of blocks (plus one for loop)
        int colsCap = 13; // max (plus 1) columns of blocks, each row has one less block
        for (int i = 1; i < rowsCap; i++) {
            for (int j = 0; j < colsCap - i; j++) {
                Collidable block = createColBlock(x, y, width, height, color[i - 1]);
                // score tracker MUST be first so color logic works
                ((Block) block).addHitListener(scoreTracker);
                ((Block) block).addHitListener(blockHitListener);
                this.blockCount.increase(1);
                block.addToGame(this);
                x += width;
            }
            y += height;
            x = 156 + (i * width);
        }

        // add paddles - 2 equidistant paddles for smooth overflow
        // first at 350 to be centered on screen, second at 1150 to be a full screen length away
        Paddle paddle1 = new Paddle(350, this.keyboardSensor);
        paddle1.addToGame(this);
        Paddle paddle2 = new Paddle(1150, this.keyboardSensor);
        paddle2.addToGame(this);
    }

    /**
     * Removes a collidable object from the game environment of the game.
     *
     * @param c the collidable object to remove
     */
    public void removeCollidable(Collidable c) {
        this.environment.removeCollidable(c);
    }

    /**
     * Removes a sprite object from the sprite collection of the game.
     *
     * @param s the sprite object to remove
     */
    public void removeSprite(Sprite s) {
        this.sprites.removeSprite(s);
    }

    /**
     * Runs the game by starting the animation loop.
     */
    public void run() {
        // set fps:
        int millisecondsPerFrame = 1000 / FPS;

        while (blockCount.getValue() > 0 && ballCount.getValue() > 0) {
            long startTime = System.currentTimeMillis();

            this.drawSurface = this.gui.getDrawSurface();
            this.sprites.notifyAllTimePassed();
            this.sprites.drawAllOn(this.drawSurface);
            this.gui.show(this.drawSurface);

            long usedTime = System.currentTimeMillis() - startTime;
            long milliSecondsLeftToSleep = millisecondsPerFrame - usedTime;
            if (milliSecondsLeftToSleep > 0) {
                this.sleeper.sleepFor(milliSecondsLeftToSleep);
            }
        }
        if (this.blockCount.getValue() == 0) {
            this.score.increase(LEVEL_UP);
            System.out.println("You Win!\nYour score is: " + this.score.getValue());
        } else {
            System.out.println("Game Over.\nYour score is: " + this.score.getValue());
        }
        this.endGame();
    }

    /**
     * Ends the game by closing the GUI and exiting the program.
     */
    public void endGame() {
        this.gui.close();
    }
}