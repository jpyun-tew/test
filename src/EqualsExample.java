public class EqualsExample {
    public static void main(String[] args) {
        String str1 = "Hello";
        String str2 = "Hello";
        String str3 = new String("Hello");
        String str4 = "hello";

        System.out.println(str1.equals(str2)); // true, 내용 동일
        System.out.println(str1.equals(str3)); // true, 내용 동일 (객체 다름)
        System.out.println(str1.equals(str4)); // false, 대소문자 다름
    }
}
