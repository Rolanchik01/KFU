public class ComplexNumber {
    private double re;
    private double im;

    public ComplexNumber() {
        re = 0.0;
        im = 0.0;
    }
    public ComplexNumber(double re, double im) {
        this.re = re;
        this.im = im;
    }
    public ComplexNumber add(ComplexNumber z) {
        double newRe = this.re + z.re;
        double newIm = this.im + z.im;
        return new ComplexNumber(newRe, newIm);
    }
    public void add2(ComplexNumber z) {
        this.re = this.re + z.re;
        this.im = this.im + z.im;
    }
    public ComplexNumber sub(ComplexNumber z) {
        double newRe = this.re - z.re;
        double newIm = this.im - z.im;
        return new ComplexNumber(newRe, newIm);
    }
    public void sub2(ComplexNumber z) {
        this.re = this.re - z.re;
        this.im = this.im - z.im;
    }
    public ComplexNumber multNumber(double a) {
        double newRe = this.re * a;
        double newIm = this.im * a;
        return new ComplexNumber(newRe, newIm);
    }
    public void multNumber2(double a) {
        this.re = this.re * a;
        this.im = this.im * a;
    }
    public ComplexNumber mult(ComplexNumber z) { // (a+bi)(c+di) = ac-bd + (bc+ad)i
        double newRe = this.re * z.re - this.im * z.im;
        double newIm = this.im*z.re + this.re * z.im;
        return new ComplexNumber(newRe, newIm);
    }
    public void mult2(ComplexNumber z) {
        double newRe = this.re * z.re - this.im * z.im;
        double newIm = this.im*z.re + this.re * z.im;
        this.re = newRe;
        this.im = newIm;
    }
    public ComplexNumber div(ComplexNumber z) {
        // Знаменатель: c^2 + d^2
        double denominator = z.re * z.re + z.im * z.im;
        // Действительная часть: (ac + bd) / знаменатель
        double newRe = (this.re * z.re + this.im * z.im) / denominator;
        // Мнимая часть: (bc - ad) / знаменатель
        double newIm = (this.im * z.re - this.re * z.im) / denominator;
        return new ComplexNumber(newRe, newIm);
    }
    public void div2(ComplexNumber z) {
        double denominator = z.re * z.re + z.im * z.im;
        double newRe = (this.re * z.re + this.im * z.im) / denominator;
        double newIm = (this.im * z.re - this.re * z.im) / denominator;
        this.re = newRe;
        this.im = newIm;
    }
    public double length() {
        return Math.sqrt(this.re*this.re + this.im*this.im);
    }
    public String toString() {
        if (this.re>0 && this.im>0) {
            return (this.re + " + " + this.im);
        } else if (this.re>0 && this.im <0) {
            return (this.re + " - " + this.im);
        } else if (this.re<0 && this.im<0) {
            return ("-"+this.re + " + " + this.im);
        } else if (this.re<0 && this.im<0) {
            return ("-"+this.re + " - " + this.im);
        } else if (this.re==0 && this.im>0) {
            return (""+this.im);
        } else if (this.re==0 && this.im<0) {
            return (" -"+this.im);
        }
    }
    public double arg() {
        return Math.atan2(this.im, this.re);
    }
    public ComplexNumber pow(double n) {
        double r = this.length();
        double phi = this.arg();
        double newRe = Math.pow(r, n) * Math.cos(n * phi);
        double newIm = Math.pow(r, n) * Math.sin(n * phi);
        return new ComplexNumber(newRe, newIm);
    }
    public boolean equals(ComplexNumber z) {
        if (this.re == z.re && this.im==z.im) {
            return true;
        } return false;
    }
}