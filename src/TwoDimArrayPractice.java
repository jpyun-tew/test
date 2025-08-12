import java.util.Arrays;

public class TwoDimArrayPractice {
//    public static void main(String[] args) {
//        // 2차원 배열 선언과 초기화
//        int[][] matrix = {
//                {1, 2, 3},
//                {4, 5, 6},
//                {7, 8, 9}
//        };
//
//        // 값 출력
//        System.out.println("첫 번째 행, 두 번째 열의 값: " + matrix[0][1]);
//
//        // 값 변경
//        matrix[2][2] = 10;
//        System.out.println("세 번째 행, 세 번째 열의 값 변경 후: " + matrix[2][2]);
//    }

//    public static void main(String[] args) {
//        int[] original = {1, 2, 3};
//        int[] copy = original; // 참조 복사
//
//        copy[0] = 100;
//
//        System.out.println("original: " + Arrays.toString(original));
//        System.out.println("copy: " + Arrays.toString(copy));
//    }

    public static void main(String[] args) {
        int[] numbers = {10, 20, 30};
        modifyArray(numbers);
        System.out.println("메서드 실행 후 numbers: " + Arrays.toString(numbers));
    }

    public static void modifyArray(int[] arr) {
        arr[1] = 999;
    }


}
