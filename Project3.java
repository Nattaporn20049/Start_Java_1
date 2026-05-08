import java.util.*;

public class Project3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String again = "y";
        do {
            System.out.println("ระบุแม่สูตรคูณ");
            int num = sc.nextInt();
            if (num < 1 || num > 12) {
                System.out.println("หาได้แค่่ 1-12");
            } else {
                for (int i = 1; i <= 12; i++) {
                    int result = num * i;
                    System.out.println(num + " x " + i + " = " + result);
                }
            }
            System.out.println("ต้องการดูแม่สูครคูรอื่นหรือไม่? y/n");
            again = sc.next();
        } while (again.equals("y"));
        System.out.println("จบการทำงาน");
    }
}