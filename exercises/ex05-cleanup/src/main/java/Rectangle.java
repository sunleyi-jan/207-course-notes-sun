/**
 * A rectangle with width and height.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Constructs a rectangle with given width and height.
   *
   * @param w the width of this rectangle
   * @param h the height of this rectangle
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Calculates and returns the area of this rectangle.
   *
   * @return the area of this rectangle
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle by the given factor.
   *
   * @param factor the scaling factor
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Checks whether this rectangle's area is larger than the other rectangle.
   *
   * @param other the rectangle to compare against
   * @return true if this rectangle has a larger area, false otherwise
   */
  public boolean isLargerThan(Rectangle other) {
    if (area() > other.area()) {
      return true;
    } else {
      return false;
    }
  }
}
