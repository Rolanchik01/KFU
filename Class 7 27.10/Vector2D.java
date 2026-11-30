import java.util.*;

public class Vector2D {
    private double x;
    private double y;

    public Vector2D() {
        this(0,0);
    }
    public Vector2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() { return x; }
    public double getY() { return y; }

    public Vector2D add(Vector2D v) {
        return new Vector2D(this.x + v.x, this.y + v.y);
    }
    public void add2(Vector2D v) {
        this.x += v.x;
        this.y += v.y;
    }
    public Vector2D sub(Vector2D v) {
        return new Vector2D(this.x - v.x, this.y - v.y);
    }
    public void sub2(Vector2D v) {
        this.x -= v.x;
        this.y -= v.y;
    }
    public Vector2D mult(double a) {
        return new Vector2D(this.x*a, this.y*a);
    }
    public void mult2(double a) {
        this.x *= a;
        this.y *= a;
    }
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
    public double length() {
        return Math.sqrt(this.x*this.x + this.y*this.y);
    }
    public double scalarProduct(Vector2D v) {
        return this.x*v.x + this.y*v.y;
    }
    public double cos(Vector2D v) {
        double numerator = scalarProduct(v);
        double denominator = this.length() * v.length();
        return numerator/denominator;
    }
    public boolean equals(Vector2D v) {
        return Double.compare(this.x, v.x) == 0 && Double.compare(this.y, v.y) == 0;
    }
}