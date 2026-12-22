package org.ohgiraffers.section01.method;

public class Application1 {
    // method == 기능 , 동작

    //main() method : java 프로그램 실행 시 제일 먼저 찾아서 호출하는 매서드
    // -> 호출 되면 {} 지정된 동작(코드) 수행
    public static void main(String[] args) {

        System.out.println("min() 매서드 호출");
        //별도로 선언한 매서드 호출하기
        Application1 application1 = new Application1();
        application1.methodA();

        application1.methodA(); //매서드 재사용 가능

        System.out.println("min() 매서드 종료");

    } // main() end
    /* 별도 매서드 선언 , 정의
    *  - 매서드 선언 : 접근제어자 반환형 매서드명 (매개변수) {}
    *  - 매서드 정의 : {} 내에 원하는 동작을 코드로 작성
    * */

    public void methodA(){
        System.out.println("methodA() 호출");
        System.out.println("methodA() 종료");
        Application1 application1 = new Application1();
        application1.methodB();
    }

    public void methodB(){
        System.out.println("methodB() 호출");
        System.out.println("methodB() 종료");
        Application1 application1 = new Application1();
        application1.methodC();
    }
    public void methodC(){
        System.out.println("methodC() 호출");
        System.out.println("methodC() 종료");
    }
}
