import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Бир күндү жазыңыз (duishombu, sheishembi, sharhembi, beihembi, juma, ishembi, jekshembi): ");
        String kun = scanner.nextLine();
        if (kun.equals("duishombu")) {
            System.out.println("Дүйшөмбү күнү Жава окуйм.");
        } else if (kun.equals("sheishembi")) {
            System.out.println("Шейшемби күнү Жава окуйм");
        } else if (kun.equals("sharshembi")) {
            System.out.println("Шаршемби  күнү Жава окуйм");
        } else if (kun.equals("beishembi")) {
            System.out.println("Бейшемби  күнү Жава окуйм");
        } else if (kun.equals("juma")) {
            System.out.println("Жума  күнү Жава окуйм");
        } else if (kun.equals("ishembi")) {
            System.out.println("Ишемби күнү спорт менен машыгам.");
        } else if (kun.equals("jekshembi")) {
            System.out.println("Жекшемби күнү эс алам.");
        } else {
            System.out.println("Мындай күн жок!");
       }
    }
}