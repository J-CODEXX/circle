package Module1;

import java.util.Scanner;

class Circle {
    double radius;

    Circle(double r) {
        radius = r;
    }

    void display() {
        double area = Math.PI * radius * radius;
        double circumference = 2 * Math.PI * radius;

        System.out.println("Radius: " + radius + ", Area: " + area + ", Circumference: " + circumference);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Radius: ");
        double r = sc.nextDouble();

        Circle c = new Circle(r);

        System.out.println();
        c.display();
    }
}