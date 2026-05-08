import java.util.*;

public class Project2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String again = "y";
        do {
            System.out.println("กรอกชื่อนักเรียน");
            String name = sc.next();

            System.out.println("กรอกคะแนน");
            int score = sc.nextInt();

            if (score > 100) {
                System.out.println("คะแนนไม่ถูกต้อง");
            } else if (score < 0) {
                System.out.println("คะแนนไม่ถูกต้อง");
            } else if (score >= 80) {
                System.out.println("นักเรียน: " + name + " ได้เกรด A");
            } else if (score >= 70) {
                System.out.println("นักเรียน: " + name + " ได้เกรด B");
            } else if (score >= 60) {
                System.out.println("นักเรียน: " + name + " ได้เกรด C");
            } else if (score >= 50) {
                System.out.println("นักเรียน: " + name + " ได้เกรด D");
            } else {
                System.out.println("นักเรียน: " + name + " ได้เกรด F");
            }

            System.out.println("ต้องการเช็คเกรดอีกไหม y/n");
            again = sc.next();
        } while (again.equals("y"));

        System.out.println("จบการทำงาน");

    }
}