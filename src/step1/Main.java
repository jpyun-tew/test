package step1;

public class Main {
    public static void main(String[] args) {
        // Person 클래스의 인스턴스 생성
        Person person1 = new Person();

        // 인스턴스의 필드 값 설정
        person1.name = "홍길동";
        person1.age = 30;

        // 인스턴스의 메서드 호출
        person1.sayHello();
        // 출력: 안녕하세요! 제 이름은 홍길동입니다. 나이는 30세입니다.


        // 두 번째 인스턴스 생성
        Person person2 = new Person();
        person2.name = "김영희";
        person2.age = 35;
        person2.sayHello();

        // 세 번째 인스턴스 생성
        Person person3 = new Person();
        person3.name = "박철수";
        person3.age = 25;
        person3.sayHello();
    }
}
