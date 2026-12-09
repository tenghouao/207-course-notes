/**
 * Represents a rectangle.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Constructs a rectangle with the given width and height.
   *
   * @param w the width of the rectangle
   * @param h the height of the rectangle
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Computes the area of the rectangle.
   *
   * @return the area of the rectangle
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle.
   *
   * @param factor the scaling factor applied to width and height
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Checks whether this rectangle has a larger area than another rectangle.
   *
   * @param other the other rectangle being compared
   * @return true if this rectangle's area is greater than the other's area
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
