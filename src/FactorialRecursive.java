public class FactorialRecursive {
    public static int factorial(int n) {
        // 기본 조건(Base Case)
        if (n == 1) {
            return 1;
        }
        // 재귀 호출(Recursive Call)
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        int number = 5;
        System.out.println("Factorial of " + number + ": " + factorial(number));
        // 출력: Factorial of 5: 120
    }
}


