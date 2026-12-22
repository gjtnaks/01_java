package com.ohgiraffers.section05.logical;

public class Application1 {
    public static void main(String[] args) {
        System.out.println("true와 true의 논리 and 연산 : " + (true && true));
        System.out.println("true와 false의 논리 and 연산 : " + (true && false));
        System.out.println("false와 true의 논리 and 연산 : " + (false && true));
        System.out.println("false와 false의 논리 and 연산 : " + (false && false));

        System.out.println("true와 true의 논리 or 연산 : " + (true || true));
        System.out.println("true와 false의 논리 or 연산 : " + (true || false));
        System.out.println("false와 true의 논리 or 연산 : " + (false || true));
        System.out.println("false와 false의 논리 or 연산 : " + (false || false));

        System.out.println("true의 논리 not 연산 : " + (!true));
        System.out.println("false의 논리 not 연산 : " + (!false));


        int a = 10;
        int b = 20;
        int c = 30;
        int d = 40;
        //&&(and)
        // 첫 비교 연산자가 true 인지 확인하고 맞다면 다음 비교 연산자를 확인
        //처음부터 false 면 다음 비교 연산자 확인하지 않아도 false 가 반환된다
        System.out.println("a가 b보다 작으면서 c가 d보다 작은지 확인 : " + (a < b && c < d));
        System.out.println("a가 b보다 작으면서 c가 d보다 큰지 확인 : " + (a < b && c > d));
        System.out.println("a가 b보다 크면서 c가 d보다 작은 확인 : " + (a > b && c < d));
        System.out.println("a가 b보다 크면서 c가 d보다 큰지 확인 : " + (a > b && c > d));

        //||(or)
        //첫 비교 연산자가 true면 뒤를 확인 안해도 true가 반환된다
        //첫 비교 연산자가 false 라도 뒤의 비교 연산자가 true면 true가 반환된다
        System.out.println("a가 b보다 작거나 c가 d보다 작은지 확인 : " + (a < b || c < d));
        System.out.println("a가 b보다 작거나 c가 d보다 큰지 확인 : " + (a < b || c > d));
        System.out.println("a가 b보다 크거나 c가 d보다 작은 확인 : " + (a > b || c < d));
        System.out.println("a가 b보다 크거나 c가 d보다 큰지 확인 : " + (a > b || c > d));

        int min = 0;
        int max = 100;
        int score = 50;
        //score 는 min 이상, max 이하가 맞는가?
        System.out.println(min <= score && score <= max);
    }
}
