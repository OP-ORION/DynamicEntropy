import java.awt.*;

public class DoublePoint {
    public double x;
    public double y;

    public DoublePoint() {
        this.x = 0.0;
        this.y = 0.0;
    }

    public DoublePoint(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public DoublePoint translate(double addX, double addY){
        return new DoublePoint(this.x + addX,this.y   +addY);
    }

    public DoublePoint translate(DoublePoint doublePoint){
        return new DoublePoint(this.x + doublePoint.x,this.y   +doublePoint.y);
    }

    public double distance(DoublePoint other){
        return Math.sqrt(((this.x - other.x) * (this.x - other.x)) + ((this.y - other.y) * (this.y - other.y)));
    }

    public double distance(Point other){
        return Math.sqrt(((this.x - other.x) * (this.x - other.x)) + ((this.y - other.y) * (this.y - other.y)));
    }

    public static DoublePoint lerp(DoublePoint start, DoublePoint end, double t) {
        double x = start.x + (end.x - start.x) * t;
        double y = start.y + (end.y - start.y) * t;
        return new DoublePoint(x, y);
    }
    public double getMagnitude(){
        return Math.sqrt((x * x) + (y * y));
    }

    @Override
    public String toString() {
        return "DoublePoint{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }
}