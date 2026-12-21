package com.ohgiraffers.section02.variable;

public class Application2 {
    public static void main(String[] args) {
        /* 변수 명명 규칙 확인 */

        //1-1. 동일한 범위 ({}, 블럭) 내에서는 동일한 변수명 사용 불가
        int age;
        //int age; //에러

        // 1-2. 예약어 사용 불가
        //int true;// 에러
        //int int; //에러

        //1-3. 대소문자를 구분한다
        int inum;
        int Inum;

        //1-4. 변수명은 숫자로 시작할 수 없다
        //int 5age; //에러
        int age5;  // 끝에 숫자가 있어도 상관없음
        int ag5e;  // 중간에 숫자가 있어도 상관없음

        // 1-5. 특수 기혼느 _(언더스코어), $(달러)만 사용 가능
        int _age;
        int age$;
        int $age;
        int a_g$e;
        //int #age; //에러

        /* java & 개발자들의 약속(규약) */
        //2-1. 변수명의 길이 제한은 없다.
        int qwertyuiopasdfghjklzxcvbnm = 10;
        System.out.println(qwertyuiopasdfghjklzxcvbnm);

        //2-2. 여러 단어의 합성어는 Camel-Case 형식으로 작성한다
        // - Camel-Case(낙타 표기법)
        // - 모든 단어를 붙여 쓰되, 연결되는 단어의 첫 글자를 대문자로 표현

        int maxAge = 10;
        int blueLine = 11;
        int redBox = 12;
        String myNameIsHeoSuMan ="오크";

        //2-3. 단어와 단어 사이를 연결할 때 _(언더스코어)를 사용하지 않는다.
        // Snake-Case : 연결되는 단어 사이를 _로 연결
        // -> 다른 언어 또는 DB와 연결 시 모호함을 발생시킬 수 있음

        int user_name;  //에러는 아니지만 개발자의 암묵적인 룰 위반으로 옐로카드 한장
        int userName; //반성하시고 고치셨군요
        int 나이 = 20;
        String 이름 ="홍길동";
        double 몸무게 = 103.5;
        System.out.println("나이 = " + 나이);
        System.out.println("이름 = " + 이름);
        System.out.println("몸무게 = " + 몸무게);


        //2-5. 변수명은 저장된 값이 어떤 의미를 가지는지 알 수 있게 작명
        int s = 100;

        //2-6. 전형적인 변수명이 있다면 사용하자
        int totalScore = 121;
        int max = Integer.MAX_VALUE;
        int min = Integer.MIN_VALUE;
        System.out.println(max);
        System.out.println(min);
        double avg = 1.23;

        //2-7. 변수명은 명사로 작성할 수 있도록 한다.
        String goHome; //동사는 권장x, 동사는 method 이름으로는 권장 변수는 명사만

        //2-8. boolean 변수 이름은 가급적 의문문으로 작명 하는게 좋다
        boolean isTrue = true;
        boolean isFalse = false;
        boolean isAlive;
        boolean isDead;



    }
}
