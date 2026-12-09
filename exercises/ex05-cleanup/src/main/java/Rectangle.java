/** A rectangle with a width and a height. */
public class Rectangle {
    private double width;
    private double height;

    /**
     * Creates a rectangle.
     *
     * @param width  the width
     * @param height the height
     */
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Returns the area of this rectangle.
     *
     * @return width times height
     */
    public double area() {
        return width * height;
    }

    /**
     * Scales both sides of this rectangle.
     *
     * @param factor the amount to multiply each side by
     */
    public void scale(double factor) {
        width *= factor;
        height *= factor;
    }

    /**
     * Returns whether this rectangle has a larger area than another.
     *
     * @param other the rectangle to compare with
     * @return true iff this area is strictly greater
     */
    public boolean isLargerThan(Rectangle other) {
        return area() > other.area();
    }
}
