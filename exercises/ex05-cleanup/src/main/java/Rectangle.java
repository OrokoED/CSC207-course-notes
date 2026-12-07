/** Represents a rectangle with a width and a height. */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a rectangle with the given dimensions.
   *
   * @param w the width of the rectangle
   * @param h the height of the rectangle
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Computes the area of this rectangle.
   *
   * @return the width multiplied by the height
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle for both dimensions.
   *
   * @param factor the multiplier for each dimension
   */
  public void scale(double factor) {
    width *= factor;
    height *= factor;
  }

  /**
   * Compares the areas of this rectangle and another rectangle.
   *
   * @param other the rectangle to compare with this one
   * @return true if this rectangle has a strictly larger area
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
