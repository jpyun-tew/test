public class VarExample {
    public static void main(String[] args) {
        // 1. 기본적인 var 사용
        var number = 10;         // int로 추론
        var text = "Hello";      // String으로 추론
        var decimal = 3.14;      // double로 추론

        System.out.println("number: " + number);
        System.out.println("text: " + text);
        System.out.println("decimal: " + decimal);

        // 2. 한 번 정해진 타입은 변경 불가 (아래 주석 해제하면 오류 발생)
//         number = "문자열"; // ❌ 오류: number는 int 타입이므로 문자열 대입 불가

        // 3. 값을 넣지 않으면 오류 (주석 해제하면 컴파일 에러)
        // var empty; // ❌ 오류: 초기값이 없어서 타입을 알 수 없음

        // 4. 배열에서 var 사용
        var numbers = new int[]{1, 2, 3}; // int[] 타입으로 추론
        for (var n : numbers) { // 반복문에서도 사용 가능
            System.out.println("배열 값: " + n);
        }

        // 5. 잘못된 배열 선언 (주석 해제하면 오류 발생)
        // var wrongArray = {1, 2, 3}; // ❌ 오류: 배열 리터럴만으로는 타입 추론 불가
    }
}
