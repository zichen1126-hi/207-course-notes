/**
 * Exercise in Checkstyle.
 */
public class Rectangle {
  private double width;
  private double height;


  /**
   * Creates a rectangle.
   *
   * @param w width of rectangle.
   *
   * @param h height of rectangle.
  */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Calculates the area of the rectangle.
   *
   * @return the area of the rectangle.
   *
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle.
   *
   * @param factor The factor the rectangle is scaled by.
   *
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Compares the size of two rectangles.
   *
   * @param other rectangle to compare to.
   *
   * @return whether the rectangle is larger than other.
   *
   */
  public boolean isLargerThan(Rectangle other) {
    if (area() > other.area()) {
      return true;
    } else {
      return false;
    }
  }
}
