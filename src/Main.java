//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    // Tạo 3 đối tượng Rectangle
        Rectangle r1 = new Rectangle(3, 4);
        Rectangle r2 = new Rectangle(5, 2);
        Rectangle r3 = new Rectangle(4.5, 3.5);

        // In thông tin từng hình
        System.out.println("Rectangle 1: " + r1);

        System.out.println("Rectangle 2: " + r2);

        System.out.println("Rectangle 3: " + r3);

        // Tìm diện tích lớn nhất
        Rectangle largest = r1;

        if (r2.getArea() > largest.getArea()) {
            largest = r2;
        }

        if (r3.getArea() > largest.getArea()) {
            largest = r3;
        }

        // Kiểm tra có nhiều hình cùng diện tích lớn nhất không
        int count = 0;

        if (r1.getArea() == largest.getArea()) {
            count++;
        }

        if (r2.getArea() == largest.getArea()) {
            count++;
        }

        if (r3.getArea() == largest.getArea()) {
            count++;
        }

        // In kết quả
        if (count > 1) {
            System.out.println("\nCo nhieu hinh co dien tich lon nhat = "
                    + largest.getArea());
        } else {
            System.out.println("\nLargest area = "
                    + largest.getArea()
                    + " (" + largest + ")");
        }
    }
}