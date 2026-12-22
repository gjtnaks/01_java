package org.ohgiraffers.section01.method;

public class Application3 {
    public static void main(String[] args) {
        Application3 application3 = new Application3();

        // - 전달 인자의 "타입"은 반드시 호출하려는 매서드의 매개변수 타입과 같아야 함!
        // - 전달 인자의 "개수"은 반드시 호출하려는 매서드의 매개변수 타입과 같아야 함!
        // - 전달 인자의 "순서"은 반드시 호출하려는 매서드의 매개변수 타입과 같아야 함!

        application3.printAge(10);
        application3.printAge(40);
        application3.printAge(40, 50);
        application3.introduce("허수만",36, '남');
    }

    // /** */ : JavaDoc 주석 -> 클래스, 매서드 설명을 작성하는 주석 , 문서화 용도
    /**
     *  전달 받은 age를 출력하는 매서드
     * @param age 나이를 의미하는 int 타입 값
     */
    public void printAge(int age){
        //매개 변수 int age ; 전달 받은 int 값을 저장하는 변수
        //age는 현재 매서드(printAge)에서만 사용 가능한 지역변수 범위를 갖음
        System.out.println("당신의 나이는 " + age + "살입니다");

        return;
    }

    /**
     *
     * @param age
     * @param age2
     */
    public void printAge(int age , int age2){
        //매개 변수 int age ; 전달 받은 int 값을 저장하는 변수
        //age는 현재 매서드(printAge)에서만 사용 가능한 지역변수 범위를 갖음
        System.out.println("당신의 나이는 " + age + "살입니다");
    }

    /**
     * 전달 받은 매개 변수 값을 이용해 소개 글을 출력하는 매서드
     * @param name 이름
     * @param age 나이
     * @param gender 성별
     */
    public void introduce(String name, int age ,char gender){
        System.out.println("이몸의 이름은 " + name + "이다 난 "
                            + age + "세로 4강 신화를 봤지 난 그런 " + gender + "자다"  );
    }


}
