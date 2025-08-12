public class ConditionExample {
    public static void main(String[] args) {
        int score = 85;
        boolean hasBonus = true;

        // 논리연산자와 조건문 함께 사용
        if (score >= 80 && hasBonus) {
            System.out.println("축하합니다! 합격입니다 🎉");
        } else {
            System.out.println("아쉽지만 불합격입니다.");
        }

        // 삼항연산자 버전
        String message = (score >= 80 && hasBonus) ? "축하합니다! 합격입니다 🎉" : "아쉽지만 불합격입니다.";
        System.out.println("결과: " + message);
    }
}
