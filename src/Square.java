public record Square(int area ) implements GeometricForm{
    @Override
    public double getArea() {
        return area * area;
    }
}
