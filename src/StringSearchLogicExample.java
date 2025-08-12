public class StringSearchLogicExample {
    public static void main(String[] args) {
        String text = "Hello, World! Welcome to Java.";

        // indexOf() : 특정 단어 또는 문자 찾기
        int indexHello = text.indexOf("Hello");
        int indexWorld = text.indexOf("World");

        // lastIndexOf() : 마지막으로 등장하는 문자/단어 찾기
        int lastIndexO = text.lastIndexOf('o');

        // equals() : 문자열 내용 비교
        String keyword = "Java";
        boolean isJava = keyword.equals("Java");

        // 논리연산자 활용
        if (indexHello != -1 && indexWorld != -1) { // AND 연산
            System.out.println("'Hello'와 'World' 둘 다 포함됨");
        }

        if (indexHello != -1 || isJava) { // OR 연산
            System.out.println("'Hello'가 있거나, 키워드가 'Java'임");
        }

        if (!isJava) { // NOT 연산
            System.out.println("키워드가 'Java'가 아님");
        }

        // 결과 출력
        System.out.println("indexOf(\"Hello\") : " + indexHello);
        System.out.println("indexOf(\"World\") : " + indexWorld);
        System.out.println("lastIndexOf('o') : " + lastIndexO);
        System.out.println("equals(\"Java\") : " + isJava);
    }
}
