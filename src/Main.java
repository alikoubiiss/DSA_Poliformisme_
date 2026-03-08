import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Shape[] v = new Shape[4];

        v[0] = new Rectangle(5, 3);
        v[1] = new Circle(5);
        v[2] = new Square(5);
        v[3] = new Circle(120);

        double res = sum(v);

        System.out.println("sum: " + res);

        print(v);

        sort(v);

        print(v);
    }

    private static void sort(Shape[] v) {
        Arrays.sort(v);
    }

    private static void print(Shape[] v) {
        for (int i = 0; i < v.length; i++){
            System.out.println("Area en posición " + (i + 1) + ": " + v[i].area() + " (" + v[i].getClass().getSimpleName() + ")");
        }
    }

    private static double sum(Shape[] v) {
        double totalsum = 0;
        for (Shape shape : v) {
            totalsum = totalsum + shape.area();
        }
        return totalsum;
    }
}

