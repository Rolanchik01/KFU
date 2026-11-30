public class Matrix2x2 {
    private double[][] matrix;
    public Matrix2x2() {
        this(0.0);
    }
    public Matrix2x2(double val) {
        this(val, val, val, val);
    }
    public Matrix2x2(double a, double b, double c, double d) {
        this(new double[][]{{a, b}, {c, d}});
    }
    public Matrix2x2(double[][] arr) {
        this.matrix = new double[2][2];

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                this.matrix[i][j] = arr[i][j];
            }
        }
    }

    public Matrix2x2 add(Matrix2x2 other) {
        double a = this.matrix[0][0] + other.matrix[0][0];
        double b = this.matrix[0][1] + other.matrix[0][1];
        double c = this.matrix[1][0] + other.matrix[1][0];
        double d = this.matrix[1][1] + other.matrix[1][1];
        return new Matrix2x2(a, b, c, d);
    }
    public void add2(Matrix2x2 other) {
        this.matrix[0][0] += other.matrix[0][0];
        this.matrix[0][1] += other.matrix[0][1];
        this.matrix[1][0] += other.matrix[1][0];
        this.matrix[1][1] += other.matrix[1][1];
    }
    public Matrix2x2 sub(Matrix2x2 other) {
        double a = this.matrix[0][0] - other.matrix[0][0];
        double b = this.matrix[0][1] - other.matrix[0][1];
        double c = this.matrix[1][0] - other.matrix[1][0];
        double d = this.matrix[1][1] - other.matrix[1][1];
        return new Matrix2x2(a, b, c, d);
    }
    public void sub2(Matrix2x2 other) {
        this.matrix[0][0] -= other.matrix[0][0];
        this.matrix[0][1] -= other.matrix[0][1];
        this.matrix[1][0] -= other.matrix[1][0];
        this.matrix[1][1] -= other.matrix[1][1];
    }
    public Matrix2x2 multNumber(double k) {
        double a = this.matrix[0][0] * k;
        double b = this.matrix[0][1] * k;
        double c = this.matrix[1][0] * k;
        double d = this.matrix[1][1] * k;
        return new Matrix2x2(a, b, c, d);
    }
    public void multNumber2(double a) {
        this.matrix[0][0] *= a;
        this.matrix[0][1] *= a;
        this.matrix[1][0] *= a;
        this.matrix[1][1] *= a;
    }
    public Matrix2x2 mult(Matrix2x2 other) {
        double a = this.matrix[0][0]*other.matrix[0][0] + this.matrix[0][1]*other.matrix[1][0];
        double b = this.matrix[0][0]*other.matrix[0][1] + this.matrix[0][1]*other.matrix[1][1];
        double c = this.matrix[1][0]*other.matrix[0][0] + this.matrix[1][1]*other.matrix[1][0];
        double d = this.matrix[1][0]*other.matrix[0][1] + this.matrix[1][1]*other.matrix[1][1];
        return new Matrix2x2(a, b, c, d);
    }
    public void mult2(Matrix2x2 other) {
        double a = this.matrix[0][0]*other.matrix[0][0] + this.matrix[0][1]*other.matrix[1][0];
        double b = this.matrix[0][0]*other.matrix[0][1] + this.matrix[0][1]*other.matrix[1][1];
        double c = this.matrix[1][0]*other.matrix[0][0] + this.matrix[1][1]*other.matrix[1][0];
        double d = this.matrix[1][0]*other.matrix[0][1] + this.matrix[1][1]*other.matrix[1][1];

        this.matrix[0][0] = a;
        this.matrix[0][1] = b;
        this.matrix[1][0] = c;
        this.matrix[1][1] = d;
    }
    public double det() {
        return (this.matrix[0][0]*this.matrix[1][1] - this.matrix[1][0]*this.matrix[0][1]);
    }
    public void transpon() {
        double a = this.matrix[0][1];
        double b = this.matrix[1][0];
        this.matrix[0][1] = b;
        this.matrix[1][0] = a;
    }
    public Matrix2x2 inverseMatrix() {
        double det = this.det();
        if (det == 0) {
            System.out.println("Ошибка: определитель равен 0, обратной матрицы не существует.");
            return new Matrix2x2();
        }
        double a = this.matrix[1][1] / det;
        double b = -this.matrix[0][1] / det;
        double c = -this.matrix[1][0] / det;
        double d = this.matrix[0][0] / det;

        return new Matrix2x2(a, b, c, d);
    }
    public Matrix2x2 equivalentDiagonal() {
        return new Matrix2x2(this.matrix[0][0], 0, 0, this.matrix[1][1]);
    }
    public Vector2D multVector(Vector2D v) {
        double x = v.getX();
        double y = v.getY();
        double newX = this.matrix[0][0] * x + this.matrix[0][1] * y;
        double newY = this.matrix[1][0] * x + this.matrix[1][1] * y;
        return new Vector2D(newX, newY);
    }
}
