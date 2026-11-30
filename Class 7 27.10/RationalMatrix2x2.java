public class RationalMatrix2x2 {
    private RationalFraction[][] matrix;

    public RationalMatrix2x2() {
        this(new RationalFraction());
    }

    public RationalMatrix2x2(RationalFraction val) {
        this(val, val, val, val);
    }
    public RationalMatrix2x2(RationalFraction a, RationalFraction b, RationalFraction c, RationalFraction d) {
        this.matrix = new RationalFraction[2][2];
        this.matrix[0][0] = a;
        this.matrix[0][1] = b;
        this.matrix[1][0] = c;
        this.matrix[1][1] = d;
    }

    public RationalMatrix2x2 add(RationalMatrix2x2 other) {
        RationalFraction a = this.matrix[0][0].add(other.matrix[0][0]);
        RationalFraction b = this.matrix[0][1].add(other.matrix[0][1]);
        RationalFraction c = this.matrix[1][0].add(other.matrix[1][0]);
        RationalFraction d = this.matrix[1][1].add(other.matrix[1][1]);
        return new RationalMatrix2x2(a, b, c, d);
    }

    public RationalMatrix2x2 mult(RationalMatrix2x2 other) {
        RationalFraction a = this.matrix[0][0].mult(other.matrix[0][0]).add(this.matrix[0][1].mult(other.matrix[1][0]));
        RationalFraction b = this.matrix[0][0].mult(other.matrix[0][1]).add(this.matrix[0][1].mult(other.matrix[1][1]));
        RationalFraction c = this.matrix[1][0].mult(other.matrix[0][0]).add(this.matrix[1][1].mult(other.matrix[1][0]));
        RationalFraction d = this.matrix[1][0].mult(other.matrix[0][1]).add(this.matrix[1][1].mult(other.matrix[1][1]));
        return new RationalMatrix2x2(a, b, c, d);
    }

    public RationalFraction det() {
        RationalFraction ad = this.matrix[0][0].mult(this.matrix[1][1]);
        RationalFraction bc = this.matrix[0][1].mult(this.matrix[1][0]);
        return ad.sub(bc);
    }

    public RationalVector2D multVector(RationalVector2D v) {
        RationalFraction newX = this.matrix[0][0].mult(v.getX()).add(this.matrix[0][1].mult(v.getY()));
        RationalFraction newY = this.matrix[1][0].mult(v.getX()).add(this.matrix[1][1].mult(v.getY()));
        return new RationalVector2D(newX, newY);
    }
}