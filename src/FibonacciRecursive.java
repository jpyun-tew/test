public class FibonacciRecursive {
    public static int fibonacci(int n) {
        // 기본 조건(Base Case)
        if (n == 0) return 0;
        if (n == 1) return 1;
        // 재귀 호출(Recursive Call)
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        int number = 6;
        System.out.println("Fibonacci of " + number + ": " + fibonacci(number));
        // 출력: Fibonacci of 6: 8
    }
}

