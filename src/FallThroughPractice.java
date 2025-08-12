import java.util.Scanner;

public class FallThroughPractice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("요일 번호를 입력하세요 (1=월, 2=화, 3=수): ");
        int day = sc.nextInt();

        // break 없는 버전
        System.out.println("\n=== break 없는 버전 ===");
        switch (day) {
            case 1:
                System.out.println("월요일");
            case 2:
                System.out.println("화요일");
            case 3:
                System.out.println("수요일");
            default:
                System.out.println("주말");
        }

        // break 있는 버전
        System.out.println("\n=== break 있는 버전 ===");
        switch (day) {
            case 1:
                System.out.println("월요일");
                break;
            case 2:
                System.out.println("화요일");
                break;
            case 3:
                System.out.println("수요일");
                break;
            default:
                System.out.println("주말");
        }
    }
}
