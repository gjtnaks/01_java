package com.ohgiraffers.firstTest;

public class FirstTest {
    public static void main(String[] args) {
        /* Application01
         * 정수형 변수 2개를 선언하여  각 20과 30으로 초기화 한 후
         * 두 수의 더하기, 빼기, 곱하기, 나누기, 나머지를 다음과 같이 출력하세요
         *
         * -- 출력 예시 --
         * 더하기 결과  : 50
         * 빼기 결과 : -10
         * 곱하기 결과 : 600
         * 나누기한 몫 : 0
         * 나누기한 나머지 : 20
         * */
        int a = 20;
        int b = 30;
        System.out.println(a + b);
        System.out.println(a - b);
        System.out.println(a * b);
        System.out.println(a / b);
        System.out.println(a % b);

        /* Application02
         * 사각형의 넓이와 둘레를 구하는 문제이다.
         * 너비 12.5 높이 36.4를 변수에 저장하고
         * 각 넓이와 둘레를 계산해 변수에 담고 아래와 같이 출력되도록 하시오
         *
         * -- 출력 예시 --
         * 면적 : 455.0
         * 둘레 : 97.8
         *  */
        double widthNum = 12.5;
        double heigth = 36.4;
        int cricNum = 2;
        System.out.println("면적 : " + ( widthNum * heigth));
        System.out.println("둘레 : " + ( (widthNum + heigth) * cricNum));

        /* Application03
         * 문자형 변수를 하나 선언 후 'a'를 대입한 후
         * 출력은 문자 'a'가 가지는 유니코드값을 출력하도록 하세요
         *
         * -- 출력 예시 --
         * 문자 a의 unicode : 97
         * */
        char bn = 'a';
        System.out.println("문자 a의 unicode : " + (bn + 0));

        /* Application04
         * 국어점수 80.5점, 수학점수 50.6점, 영어점수 70.8점을 실수 형태로 저장한 뒤
         * 총점과 평균을 정수 형태로 출력하세요
         *
         * -- 출력 예시 --
         * 총점 : 201
         * 평균 : 67
         *  */
        int korean = 805;
        int math = 506;
        int english = 708;
        int total = (korean + english + math) /10;
        int average = (korean + english + math) /30;
        System.out.println(" 총점 : " + total);
        System.out.println("  평균 : " + average);

    }
}
