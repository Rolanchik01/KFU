public class ComplexMatrix2x2 {
    private ComplexNumber[][] matrix;

    public ComplexMatrix2x2() {
        this(new ComplexNumber());
    }

    public ComplexMatrix2x2(ComplexNumber val) {
        this(val, val, val, val);
    }

    public ComplexMatrix2x2(ComplexNumber a, ComplexNumber b, ComplexNumber c, ComplexNumber d) {
        this.matrix = new ComplexNumber[2][2];
        this.matrix[0][0] = a;
        this.matrix[0][1] = b;
        this.matrix[1][0] = c;
        this.matrix[1][1] = d;
    }

    public ComplexMatrix2x2 add(ComplexMatrix2x2 other) {
        ComplexNumber a = this.matrix[0][0].add(other.matrix[0][0]);
        ComplexNumber b = this.matrix[0][1].add(other.matrix[0][1]);
        ComplexNumber c = this.matrix[1][0].add(other.matrix[1][0]);
        ComplexNumber d = this.matrix[1][1].add(other.matrix[1][1]);
        return new ComplexMatrix2x2(a, b, c, d);
    }

    public ComplexMatrix2x2 mult(ComplexMatrix2x2 other) {
        ComplexNumber a = this.matrix[0][0].mult(other.matrix[0][0]).add(this.matrix[0][1].mult(other.matrix[1][0]));
        ComplexNumber b = this.matrix[0][0].mult(other.matrix[0][1]).add(this.matrix[0][1].mult(other.matrix[1][1]));
        ComplexNumber c = this.matrix[1][0].mult(other.matrix[0][0]).add(this.matrix[1][1].mult(other.matrix[1][0]));
        ComplexNumber d = this.matrix[1][0].mult(other.matrix[0][1]).add(this.matrix[1][1].mult(other.matrix[1][1]));
        return new ComplexMatrix2x2(a, b, c, d);
    }

    public ComplexNumber det() {
        ComplexNumber ad = this.matrix[0][0].mult(this.matrix[1][1]);
        ComplexNumber bc = this.matrix[0][1].mult(this.matrix[1][0]);
        return ad.sub(bc);
    }

    public ComplexVector2D multVector(ComplexVector2D v) {
        ComplexNumber newX = this.matrix[0][0].mult(v.getX()).add(this.matrix[0][1].mult(v.getY()));
        ComplexNumber newY = this.matrix[1][0].mult(v.getX()).add(this.matrix[1][1].mult(v.getY()));
        return new ComplexVector2D(newX, newY);
    }
}