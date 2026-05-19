public class Excercise2 {

    private float length = 1.0f;
    private float width = 1.0f;

    public Excercise2() {

    }

    public Excercise2(float length, float width) {
        this.length = length;
        this.width = width;
    }

    public float getLength() {
        return length;
    }

    public void setLength(float length) {
        this.length = length;
    }

    public float getWidth() {
        return width;
    }

    public void setWidth(float width) {
        this.width = width;
    }

    public double getArea() {
        return length * width;
    }

    public double getPerimeter() {
        return 2 * (length + width);
    }

    @SuppressWarnings("override")
    public String toString() {
        return "Excercise2[length=" + length + ", width=" + width + "]";
    }
}