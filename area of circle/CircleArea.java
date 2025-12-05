import java.util.Scanner;

class CircleInfo {

    private double radius;

    public CircleInfo(double radius) {
        this.radius = radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }
}

public class CircleArea {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius: ");
        double r = sc.nextDouble();

        CircleInfo c = new CircleInfo(r);

        System.out.println("Radius = " + c.getRadius());
        System.out.println("Area = " + c.getArea());
    }
}
