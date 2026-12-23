package org.ohgiraffers.section01.method;


public class Application6 {
    public static void main(String[] args) {
        //다른 패키지에 존재하는 클래스를 가져와서 사용하려면
        //어디에 위치한 클래스인지 패키지명 + 클래스명을 모두 명시
        org.ohgiraffers.section01.method.Calculator calculator = new org.ohgiraffers.section01.method.Calculator();

    }
}
