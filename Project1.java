import java.util.*;

public class Project1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String again = "y";
        do {

            System.out.println("ใส่ตัวเลขที่: 1");
            double num1 = sc.nextDouble();

            System.out.println("ใส่ตัวเลขที่: 2");
            double num2 = sc.nextDouble();

            System.out.println("คุณใส่ : " + num1 + " และ " + num2);
            System.out.println("เลือกการคำนวณ (+ , - , * , /, %): ");
            String op = sc.next();

            double result = 0;
            if (op.equals("+")) {
                result = num1 + num2;
            } else if (op.equals("-")) {
                result = num1 - num2;
            } else if (op.equals("*")) {
                result = num1 * num2;
            } else if (op.equals("/")) {
                if (num2 == 0) {
                    System.out.println("หารด้วย 0 ไม้ได้!!");
                } else {
                    result = num1 / num2;
                }
            } else if (op.equals("%")) {
                result = num1 % num2;
            } else {
                System.out.println("ไม่มีตัวดำเนินการ");
            }
            System.out.println("ผลลัพธ์ : " + result);

            System.out.println("คำนวณอีกไหม? (y/n)");

            again = sc.next();
        } while (again.equals("y"));
        System.out.println("Thank You!");

    }
}
