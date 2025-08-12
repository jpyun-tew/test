public class NullVsEmptyExample {
    public static void main(String[] args) {
        String nullStr = null;  // null 참조
        String emptyStr = "";   // 빈 문자열

        // 1. Null 값 출력
        System.out.println("nullStr: " + nullStr); // null 출력

        // 2. 빈 문자열 값 출력
        System.out.println("emptyStr: \"" + emptyStr + "\""); // ""

        // 3. 문자열 길이 확인
        try {
            System.out.println("nullStr length: " + nullStr.length());
        } catch (NullPointerException e) {
            System.out.println("nullStr은 length() 호출 시 NullPointerException 발생!");
        }

        System.out.println("emptyStr length: " + emptyStr.length()); // 0

        // 4. 안전하게 null 체크
        if (nullStr != null && !nullStr.isEmpty()) {
            System.out.println("nullStr은 비어있지 않습니다.");
        } else {
            System.out.println("nullStr은 null이거나 비어있습니다.");
        }

        if (emptyStr != null && !emptyStr.isEmpty()) {
            System.out.println("emptyStr은 비어있지 않습니다.");
        } else {
            System.out.println("emptyStr은 null이거나 비어있습니다.");
        }
    }
}
