public class RationalFraction {
    private int numerator;
    private int denominator;

    public RationalFraction() {
        this(0,1);
    }
    public RationalFraction(int numerator, int denominator) {
        this.numerator = numerator;
        this.denominator = denominator;
        this.reduce();
    }

    private int nod(int a, int b) {
        // Берем модули на случай, если пришло отрицательное число (НОД всегда положительный)
        a = Math.abs(a);
        b = Math.abs(b);

        while (b != 0) {
            int temp = b;     // запоминаем текущий делитель
            b = a % b;        // в b кладем остаток от деления
            a = temp;         // в a кладем прошлый делитель
        }

        return a; // Когда b станет 0, в a будет лежать наш НОД
    }

    public void reduce() {
        if (this.numerator==0) {
            this.denominator=1; return;
        }
        int nod = nod(this.numerator,this.denominator);
        this.numerator /= nod;
        this.denominator /= nod;
    }
    public RationalFraction add(RationalFraction f) {
        int newNumerator = this.numerator * f.denominator + f.numerator * this.denominator;
        int newdenominator = this.denominator * f.denominator;
        return new RationalFraction(newNumerator, newdenominator);
    }
    public void add2(RationalFraction f) {
        this.numerator = this.numerator * f.denominator + f.numerator * this.denominator;
        this.denominator = this.denominator * f.denominator;
        this.reduce();
    }
    public RationalFraction sub(RationalFraction f) {
        int newNumerator = this.numerator*f.denominator - f.numerator*this.denominator;
        int newdenominator = this.denominator * f.denominator;
        return new RationalFraction(newNumerator, newdenominator);
    }
    public void sub2(RationalFraction f) {
        this.numerator = this.numerator * f.denominator - f.numerator * this.denominator;
        this.denominator = this.denominator * f.denominator;
        this.reduce();
    }
    public RationalFraction mult(RationalFraction f) {
        int newNumerator = this.numerator * f.numerator;
        int newdenominator = this.denominator * f.denominator;
        return new RationalFraction(newNumerator, newdenominator);
    }
    public void mult2(RationalFraction f) {
        this.numerator = this.numerator * f.numerator;
        this.denominator = this.denominator * f.denominator;
        this.reduce();
    }
    public RationalFraction div(RationalFraction f) {
        int newNumerator = this.numerator * f.denominator;
        int newdenominator = this.denominator * f.numerator;
        return new RationalFraction(newNumerator, newdenominator);
    }
    public void div2(RationalFraction f) {
        this.numerator = this.numerator * f.denominator;
        this.denominator = this.denominator * f.numerator;
        this.reduce();
    }
    public String toString() {
        return numerator + "/" + denominator;
    }
    public double value() {
        return (double) numerator/denominator;
    }
    public boolean equals(RationalFraction f) {
        this.reduce();
        f.reduce();
        if (this.numerator == f.numerator && this.denominator == f.denominator) {
            return true;
        } return false;
    }
    public int numberPart() {
        return numerator/denominator;
    }
}