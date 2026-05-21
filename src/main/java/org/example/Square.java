package org.example;

public class Square {

    private double x1, y1;
    private double x2, y2;
    private double x3, y3;
    private double x4, y4;

    public Square(double x, double y, double side) {
        this.x1 = x;
        this.y1 = y;
        this.x2 = x + side;
        this.y2 = y;
        this.x3 = x + side;
        this.y3 = y + side;
        this.x4 = x;
        this.y4 = y + side;
    }

    public double getSide() {
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    }

    public double getPerimeter() {
        return 4 * getSide();
    }


    public double getArea() {
        return Math.pow(getSide(), 2);
    }


    public boolean isValid() {
        double side = getSide();
        double s2 = Math.sqrt(Math.pow(x3 - x2, 2) + Math.pow(y3 - y2, 2));
        double s3 = Math.sqrt(Math.pow(x4 - x3, 2) + Math.pow(y4 - y3, 2));
        double s4 = Math.sqrt(Math.pow(x1 - x4, 2) + Math.pow(y1 - y4, 2));
        return Math.abs(side - s2) < 1e-9
                && Math.abs(side - s3) < 1e-9
                && Math.abs(side - s4) < 1e-9
                && side > 0;
    }

    @Override
    public String toString() {
        return String.format(
                "Square[side=%.2f, perimeter=%.2f, area=%.2f, " +
                        "A(%.2f,%.2f) B(%.2f,%.2f) C(%.2f,%.2f) D(%.2f,%.2f)]",
                getSide(), getPerimeter(), getArea(),
                x1, y1, x2, y2, x3, y3, x4, y4
        );
    }
}