public class TriangleEQ extends Shape {
    private final double baseLength;
    private final double heightSide;

    public TriangleEQ(double baseLength, double heightSide) {
        this.baseLength = baseLength;
        this.heightSide = heightSide;
    }

    @Override
    public double area() {
        return baseLength * heightSide / 2;
    }
}
