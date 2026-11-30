public class RationalComplexNumber {
    private RationalFraction re;
    private RationalFraction im;

    public RationalComplexNumber() {
        this(new RationalFraction(), new RationalFraction());
    }

    public RationalComplexNumber(RationalFraction re, RationalFraction im) {
        this.re = re;
        this.im = im;
    }

    public RationalComplexNumber add(RationalComplexNumber z) {
        return new RationalComplexNumber(this.re.add(z.re), this.im.add(z.im));
    }

    public RationalComplexNumber sub(RationalComplexNumber z) {
        return new RationalComplexNumber(this.re.sub(z.re), this.im.sub(z.im));
    }

    public RationalComplexNumber mult(RationalComplexNumber z) {
        RationalFraction newRe = this.re.mult(z.re).sub(this.im.mult(z.im));
        RationalFraction newIm = this.re.mult(z.im).add(this.im.mult(z.re));
        return new RationalComplexNumber(newRe, newIm);
    }

    public String toString() {
        if (this.im.value() == 0) return this.re.toString();
        if (this.re.value() == 0) return this.im.toString() + " * i";
        if (this.im.value() > 0) {
            return this.re.toString() + " + " + this.im.toString() + " * i";
        }
        else {
            RationalFraction absIm = this.im.mult(new RationalFraction(-1, 1));
            return this.re.toString() + " - " + absIm.toString() + " * i";
        }
    }
}