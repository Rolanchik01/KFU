public class  RationalComplexVector2D {
    private RationalComplexNumber x;
    private RationalComplexNumber y;

    public RationalComplexVector2D() {
        this(new RationalComplexNumber(), new RationalComplexNumber());
    }
    public RationalComplexVector2D(RationalComplexNumber x, RationalComplexNumber y) {
        this.x = x;
        this.y = y;
    }
    public RationalComplexVector2D add(RationalComplexVector2D v) {
        return new RationalComplexVector2D(this.x.add(v.x), this.y.add(v.y));
    }
    public String toString() {
        return "(" + this.x.toString() + ", " + this.y.toString() + ")";
    }
    public RationalComplexNumber scalarProduct(RationalComplexVector2D v) {
        return this.x.mult(v.x).add(this.y.mult(v.y));
    }
    // getters для 7 задания
    public RationalComplexNumber getX() { return x; }
    public RationalComplexNumber getY() { return y; }
}