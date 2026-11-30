import java.util.*;
public class Segment {
    private Point start;
    private Point end;

    public Segment(Point start, Point end) {
        this.start = start;
        this.end = end;
    }
    public double length() {
        return start.distanceTo(end);
    }
    public Point midpoint() {
        double midX = (start.getX()+end.getX())/2.0;
        double midY = (start.getY()+end.getY())/2.0;
        return new Point(midX,midY);
    }
    public boolean isHorizontal() {
        if (start.getY()>=end.getY()) {
            return true;
        } return false;
    }
    public boolean isVertical() {
        if (start.getX()>=end.getX()) {
            return true;
        } return false;
    }
    public void move(double dx, double dy) {
        start.move(dx, dy);
        end.move(dx, dy);
    }
}