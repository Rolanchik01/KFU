public class RationalComplexMatrix2x2 {
    private RationalComplexNumber[][] matrix;

    public RationalComplexMatrix2x2() {
        this(new RationalComplexNumber());
    }
    public RationalComplexMatrix2x2(RationalComplexNumber val) {
        this(val, val, val, val);
    }
    public RationalComplexMatrix2x2(RationalComplexNumber a, RationalComplexNumber b, RationalComplexNumber c, RationalComplexNumber d) {
        this.matrix = new RationalComplexNumber[2][2];
        this.matrix[0][0] = a;
        this.matrix[0][1] = b;
        this.matrix[1][0] = c;
        this.matrix[1][1] = d;
    }
    public RationalComplexMatrix2x2 add(RationalComplexMatrix2x2 other) {
        RationalComplexNumber a = this.matrix[0][0].add(other.matrix[0][0]);
        RationalComplexNumber b = this.matrix[0][1].add(other.matrix[0][1]);
        RationalComplexNumber c = this.matrix[1][0].add(other.matrix[1][0]);
        RationalComplexNumber d = this.matrix[1][1].add(other.matrix[1][1]);
        return new RationalComplexMatrix2x2(a, b, c, d);
    }
    public RationalComplexMatrix2x2 mult(RationalComplexMatrix2x2 other) {
        RationalComplexNumber a = this.matrix[0][0].mult(other.matrix[0][0])
                .add(this.matrix[0][1].mult(other.matrix[1][0]));
        RationalComplexNumber b = this.matrix[0][0].mult(other.matrix[0][1])
                .add(this.matrix[0][1].mult(other.matrix[1][1]));
        RationalComplexNumber c = this.matrix[1][0].mult(other.matrix[0][0])
                .add(this.matrix[1][1].mult(other.matrix[1][0]));
        RationalComplexNumber d = this.matrix[1][0].mult(other.matrix[0][1])
                .add(this.matrix[1][1].mult(other.matrix[1][1]));
        return new RationalComplexMatrix2x2(a, b, c, d);
    }
    public RationalComplexNumber det() {
        RationalComplexNumber ad = this.matrix[0][0].mult(this.matrix[1][1]);
        RationalComplexNumber bc = this.matrix[0][1].mult(this.matrix[1][0]);
        return ad.sub(bc);
    }
    public RationalComplexVector2D multVector(RationalComplexVector2D v) {
        RationalComplexNumber newX = this.matrix[0][0].mult(v.getX())
                .add(this.matrix[0][1].mult(v.getY()));
        RationalComplexNumber newY = this.matrix[1][0].mult(v.getX())
                .add(this.matrix[1][1].mult(v.getY()));
        return new RationalComplexVector2D(newX, newY);
    }
}