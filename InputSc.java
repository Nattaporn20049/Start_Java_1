import java.util.*;

public class InputSc {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("ป้อนชื่อ = ");
        String name = sc.nextLine();

        System.out.print("ป้อนอายุ = ");
        int age = sc.nextInt();

        int year = 2569 - age;

        System.out.println("คุณชื่อ : " + name);
        System.out.println("คุณอายุ : " + age);
        System.out.println("คุณเกิดปี : " + year);
    }
}