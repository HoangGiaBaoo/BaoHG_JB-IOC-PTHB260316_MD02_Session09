import java.util.Scanner;

class Rectangle {

    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getArea() {
        return width * height;
    }

    public double getPerimeter() {
        return (width + height) * 2;
    }

    public void printInfo() {
        System.out.println("Chiều rộng: " + width);
        System.out.println("Chiều cao: " + height);
        System.out.println("Diện tích: " + getArea());
        System.out.println("Chu vi: " + getPerimeter());
    }
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        System.out.print("Nhập chiều rộng: ");
        double width = s.nextDouble();

        System.out.print("Nhập chiều cao: ");
        double height = s.nextDouble();

        Rectangle r = new Rectangle(width, height);

        System.out.println("\nThông tin hình chữ nhật:");
        r.printInfo();
    }
}

