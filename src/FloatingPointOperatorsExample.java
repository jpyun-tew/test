public class FloatingPointOperatorsExample {
    public static void main(String[] args) {
        float f1 = 7.5f;
        float f2 = 2.5f;

        double d1 = 10.0;
        double d2 = 3.0;

        // float 연산
        System.out.println("f1 + f2 = " + (f1 + f2));  // 10.0
        System.out.println("f1 - f2 = " + (f1 - f2));  // 5.0
        System.out.println("f1 * f2 = " + (f1 * f2));  // 18.75
        System.out.println("f1 / f2 = " + (f1 / f2));  // 3.0

        // double 연산
        System.out.println("d1 + d2 = " + (d1 + d2));  // 13.0
        System.out.println("d1 - d2 = " + (d1 - d2));  // 7.0
        System.out.println("d1 * d2 = " + (d1 * d2));  // 30.0
        System.out.println("d1 / d2 = " + (d1 / d2));  // 3.333...
    }
}

