import biuoop.GUI;
import biuoop.Sleeper;
import biuoop.DrawSurface;

/**
 * The Game class represents a game environment where sprites and collidables
 * interact. It provides methods to initialize and run the game.
 */
public class Game {
    private SpriteCollection sprites;
    private GameEnvironment environment;

    private GUI gui;
    private Sleeper sleeper;
    private DrawSurface drawSurface;
    private biuoop.KeyboardSensor keyboardSensor;

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int FPS = 60;
    private static final float SATURATION = 0.9f;
    private static final float BRIGHTNESS = 0.9f;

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
        double randSpeed = Math.random() * 10 + 3;
        ballCreation.setVelocity(Velocity.fromAngleAndSpeed(randAngle, randSpeed));
        return ballCreation;
    }

    /**
     * Initializes the game by creating and adding blocks, balls, and paddles.
     */
    public void initialize() {
        // add borders
        int bordW = 20;
        Collidable lW = createColBlock(0, 0, bordW, HEIGHT, java.awt.Color.GRAY);
        Collidable rW = createColBlock(WIDTH - bordW, 0, bordW, HEIGHT, java.awt.Color.GRAY);
        Collidable tW = createColBlock(0, 0, WIDTH, bordW, java.awt.Color.GRAY);
        Collidable bW = createColBlock(0, HEIGHT - bordW, WIDTH, bordW, java.awt.Color.GRAY);
        bW.addToGame(this);
        lW.addToGame(this);
        rW.addToGame(this);
        tW.addToGame(this);

        // add ball(s)
        for (int i = 0; i < 2; i++) {
            java.awt.Color randBallColor = java.awt.Color.getHSBColor((float) Math.random(), SATURATION, BRIGHTNESS);
            int randR = 10;
            int randX = (int) (Math.random() * (WIDTH - 100) + 50);
            int randY = (int) (Math.random() * (HEIGHT - 400) + 300);
            Ball ball = createBall(randX, randY, randR, randBallColor);
            ball.addToGame(this);
        }

        // add blocks
        java.awt.Color[] color = {
                java.awt.Color.GRAY, java.awt.Color.RED,
                java.awt.Color.YELLOW, java.awt.Color.BLUE,
                java.awt.Color.PINK, java.awt.Color.GREEN };
        int y = 100;
        int x = 156;
        int width = 52;
        int height = 20;

        for (int i = 1; i < 7; i++) {
            for (int j = 0; j < 13 - i; j++) {
                Collidable block = createColBlock(x, y, width, height, color[i - 1]);
                block.addToGame(this);
                x += width;
            }
            y += height;
            x = 156 + (i * width);
        }

        // add paddle
        Paddle paddle = new Paddle(this.keyboardSensor);
        paddle.addToGame(this);
    }

    /**
     * Runs the game by starting the animation loop.
     */
    public void run() {
        // set fps:
        int framesPerSecond = FPS;
        int millisecondsPerFrame = 1000 / framesPerSecond;

        while (true) {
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
    }

    /**
     * The main method serves as the entry point for the program.
     * It initializes and runs the game.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        Game game = new Game();
        game.initialize();
        game.run();
    }
}