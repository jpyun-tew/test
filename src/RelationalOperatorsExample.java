public class RelationalOperatorsExample {
    public static void main(String[] args) {
        int x = 10;
        int y = 20;

        System.out.println("x == y: " + (x == y));   // false
        System.out.println("x != y: " + (x != y));   // true
        System.out.println("x > y: " + (x > y));     // false
        System.out.println("x < y: " + (x < y));     // true
        System.out.println("x >= 10: " + (x >= 10)); // true
        System.out.println("y <= 15: " + (y <= 15)); // false

        int c = 5;
        long d = 10L;
        long result = c + d;
        System.out.println(result);

        double pi = 3.14159;
        int intpi = (int) pi;
        System.out.println(intpi);
    }
}
