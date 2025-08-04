import biuoop.DrawSurface;

/**
 * The Block class represents a rectangular block that can be collided with.
 * It implements the Collidable interface and provides methods to handle
 * collisions and retrieve the block's collision rectangle.
 */
public class Block implements Collidable, Sprite {
    private Rectangle rectangle;
    private java.awt.Color color;

    /**
     * Constructor for Block with the specified rectangle and color.
     *
     * @param rect  the rectangle representing the block's shape
     * @param color the color of the block
     */
    public Block(Rectangle rect, java.awt.Color color) {
        this.rectangle = new Rectangle(rect.getUpperLeft(), rect.getWidth(), rect.getHeight());
        this.color = color;
    }

    /**
     * Returns the collision rectangle of the block.
     *
     * @return a new Rectangle object representing the block's collision area
     */
    public Rectangle getCollisionRectangle() {
        return new Rectangle(this.rectangle.getUpperLeft(),
                this.rectangle.getWidth(), this.rectangle.getHeight());
    }

    /**
     * Returns the color of the block.
     *
     * @return the color of the block
     */
    public java.awt.Color getColor() {
        return this.color;
    }

    /**
     * Method to draw the Block on a given DrawSurface.
     *
     * @param surface the DrawSurface to draw on
     */
    public void drawOn(DrawSurface surface) {
        // set the color
        surface.setColor(this.color);
        // draw the rectangle
        int x = (int) this.rectangle.getUpperLeft().getX();
        int y = (int) this.rectangle.getUpperLeft().getY();
        int width = (int) this.rectangle.getWidth();
        int height = (int) this.rectangle.getHeight();
        surface.fillRectangle(x, y, width, height);
        // draw the outline
        surface.setColor(java.awt.Color.BLACK);
        surface.drawRectangle(x, y, width, height);
    }

    /**
     * Handles the collision of an object with the block. Given a point on the
     * block, returns the adjusted bounce off velocity
     *
     * @param collisionPoint  the point where the collision occurs
     * @param currentVelocity the current velocity of the object before collision
     * @return the new velocity of the object after the collision
     */
    public Velocity hit(Point collisionPoint, Velocity currentVelocity) {
        // first check if the collision point is equivalent to any of the corners
        Point upperLeft = this.rectangle.getUpperLeft();
        Point upperRight = new Point(upperLeft.getX() + this.rectangle.getWidth(),
                upperLeft.getY());
        Point lowerLeft = new Point(upperLeft.getX(),
                upperLeft.getY() + this.rectangle.getHeight());
        Point lowerRight = new Point(upperLeft.getX() + this.rectangle.getWidth(),
                upperLeft.getY() + this.rectangle.getHeight());
        if (collisionPoint.equivPoint(upperLeft) || collisionPoint.equivPoint(upperRight)
                || collisionPoint.equivPoint(lowerLeft) || collisionPoint.equivPoint(lowerRight)) {
            // if the point is equivalent to any of the corners, reverse both x and y
            // velocities
            return new Velocity(-currentVelocity.getDx(), -currentVelocity.getDy());
        }
        // check if the point is on the left or right edge
        if (Point.doubleEquals(collisionPoint.getX(), upperLeft.getX())
                || Point.doubleEquals(collisionPoint.getX(), upperRight.getX())) {
            // if the point is on the left or right edge, reverse the x velocity
            return new Velocity(-currentVelocity.getDx(), currentVelocity.getDy());
        }
        // check if the point is on the top or bottom edge
        if (Point.doubleEquals(collisionPoint.getY(), upperLeft.getY())
                || Point.doubleEquals(collisionPoint.getY(), lowerLeft.getY())) {
            // if the point is on the top or bottom edge, reverse the y velocity
            return new Velocity(currentVelocity.getDx(), -currentVelocity.getDy());
        }
        // edge case: if the point is not on rectangle, return the current velocity
        return currentVelocity;
    }

    /**
     * Notifies the block that time has passed.
     * Currently, no action is needed for Block in this implementation.
     */
    public void timePassed() {
        // No action needed for Block in this implementation
        return;
    }

    /**
     * Adds the block to the game.
     *
     * @param game the game to which the block will be added
     */
    public void addToGame(Game game) {
        // add to both collidable and sprite lists
        game.addCollidable(this);
        game.addSprite(this);
    }
}
