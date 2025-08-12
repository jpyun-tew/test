public class VarargsExample {

    // 메시지와 여러 개의 점수를 받아 평균을 구하는 메서드
    public static void printAverage(String subject, double... scores) {
        if (scores.length == 0) {
            System.out.println(subject + " 점수가 없습니다.");
            return;
        }

        double sum = 0;
        for (double score : scores) {
            sum += score;
        }
        double average = sum / scores.length;

        System.out.println(subject + " 평균 점수: " + average);
//        System.out.printf("%s 평균 점수: %.2f%n", subject, average);
    }

    public static void main(String[] args) {
        // 호출 예시
        printAverage("수학", 90, 85, 100);
        printAverage("영어", 75, 80);
        printAverage("과학");
    }
}






