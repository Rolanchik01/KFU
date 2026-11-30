public class RationalVector2D {
    private RationalFraction x;
    private RationalFraction y;

    public RationalVector2D() {
        this(new RationalFraction(0, 1), new RationalFraction(0, 1));
    }
    public RationalVector2D(RationalFraction x, RationalFraction y) {
        this.x = x;
        this.y = y;
    }
    public RationalFraction getX() { return x; }
    public RationalFraction getY() { return y; }

    public RationalVector2D add(RationalVector2D v) {
        RationalFraction newX = this.x.add(v.x);
        RationalFraction newY = this.y.add(v.y);
        return new RationalVector2D(newX, newY);
    }
    public String toString() {
        return "(" + this.x.toString() + ", " + this.y.toString() + ")";
    }
    public double length() {
        double xVal = this.x.value();
        double yVal = this.y.value();
        return Math.sqrt(xVal * xVal + yVal * yVal);
    }
    public RationalFraction scalarProduct(RationalVector2D v) {
        RationalFraction multX = this.x.mult(v.x);
        RationalFraction multY = this.y.mult(v.y);
        return multX.add(multY);
    }
    public boolean equals(RationalVector2D v) {
        return this.x.equals(v.x) && this.y.equals(v.y);
    }
}