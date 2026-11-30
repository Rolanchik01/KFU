public class ComplexVector2D {
    private ComplexNumber x;
    private ComplexNumber y;
    public ComplexVector2D() {
        this(new ComplexNumber(), new ComplexNumber());
    }
    public ComplexVector2D(ComplexNumber x, ComplexNumber y) {
        this.x = x;
        this.y = y;
    }
    public ComplexVector2D add(ComplexVector2D v) {
        return new ComplexVector2D(this.x.add(v.x), this.y.add(v.y));
    }
    public String toString() {
        return "(" + this.x.toString() + ", " + this.y.toString() + ")";
    }
    public ComplexNumber scalarProduct(ComplexVector2D v) {
        ComplexNumber multX = this.x.mult(v.x);
        ComplexNumber multY = this.y.mult(v.y);
        return multX.add(multY);
    }
    public boolean equals(ComplexVector2D v) {
        return this.x.equals(v.x) && this.y.equals(v.y);
    }
}