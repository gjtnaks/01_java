package com.ohgiraffers.section06.ternary;

public class Application1 {
    public static void main(String[] args) {
        /* 삼항 연산자 if for 다음으로 많이 쓰는 것
        *  조건식 ? true 인경우 : false일 경우
        * */

        int num1 = 10;
        int num2 = -10;

        /* 양수 음수 판별*/
        String result1 =  num1 > 0 ? "양수" : "음수";
        String result2 =  num2 > 0 ? "양수" : "음수";

        System.out.println("result1 = " + result1);
        System.out.println("result2 = " + result2);

        char gender1 = '남';
        char gender2 = '여';

        String result3 = gender1 == '남' ? "남자입니다" : "여자입니다";
        System.out.println("저사람은 " + result3);
        String result4 = gender2 == '남' ? "남자입니다" : "여자입니다";
        System.out.println("저사람은 " + result4);

        System.out.println("=== 삼항 연산자 중첩 사용 ===");

        int num = -10;

        String result5 = num == 0 ? "0 입니다" : (num > 0 ? "양수입니다" : "음수입니다");
        System.out.println("당신의 정체를 드러내 주세요 -> " + result5);




    }
}
