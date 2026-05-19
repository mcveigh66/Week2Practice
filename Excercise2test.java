public class Excercise2test {

    public static void main(String[] args) {

        Excercise2 rect1 = new Excercise2(5.0f, 3.0f);
        Excercise2 rect2 = new Excercise2(7.5f, 4.5f);

        // Display first rectangle details
        System.out.println("Rectangle 1");
        System.out.println(rect1);
        System.out.println("Area: " + rect1.getArea());
        System.out.println("Perimeter: " + rect1.getPerimeter());

        System.out.println();

        // Display second rectangle details
        System.out.println("Rectangle 2");
        System.out.println(rect2);
        System.out.println("Area: " + rect2.getArea());
        System.out.println("Perimeter: " + rect2.getPerimeter());
    }
}
