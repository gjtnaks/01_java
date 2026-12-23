package com.ohgiraffers.twoTest;

import java.util.Scanner;

public class ThirdTest {
    public static void main(String[] args) {
        /* 다음 조건을 만족하는 프로그램을 작성하시오.
         *   구현 클래스 Calculator, Application01
         *   구현 내용
         *   Calculator
         *   - checkMethod(): void 설명 : 함수 호출, 확인용 메소드
         *   - sumTwoNumber(a:int, b:int): int 설명 : 두 수를 입력 받아 합을 리턴한다.
         *   - minusTwoNumber(a:int, b:int): int 설명 : 두 수를 입력 받아 차를 리턴한다.
         *   - multiTwoNumber(a:int, b:int): int 설명 : 두 수를 입력 받아 곱한 값을 리턴한다.
         *   - divideTwoNumber(a:int, b:int): int 설명 : 두 수를 입력 받아 나눈 값을 리턴한다.
         *
         *   Application01
         *   - main(args:String[]): void 설명 : 모든 메소드는 main 함수에서 호출하여 출력한다.
         *   // 메소드 호출 확인용 메소드 호출
         *   // 10, 20 두 개의 정수를 매개변수로 하여 두 수를 더하는 메소드 호출 후 리턴값 출력
         *   // 10, 5 두 개의 정수를 매개변수로 하여 두 수의 차를 구하는 메소드 호출 후 리턴값 출력
         *   // 10, 5 두 개의 정수를 매개변수로 하여 두 수의 곱을 구하는 메소드 호출 후 리턴값 출력
         *   // 10, 5 두 개의 정수를 매개변수로 하여 두 수의 몫을 구하는 메소드 호출 후 리턴값 출력
         *
         *   * Application
         *     - Calculator calc = new Calculator()
         *     - 이 구문은 Calculator 메소드를 호출하기 위해 추가한다.
         *
         *   실행 결과
         *   - 메소트 호출 확인
         *   - 10과 20의 합 : 30
         *   - 10과 5의 차 : 5
         *   - 10과 5의 곱 : 50
         *   - 10과 5의 나눈 후 몫 : 2
         *  */
        Calculator calculator = new Calculator();
        calculator.sumTwoNumber();
        System.out.println("10과 20의 합 : " + calculator.sumTwoNumber(10 , 20));
        System.out.println("10과 20의 차 : " + calculator.minusTwoNumber(10 , 5));
        System.out.println("10과 20의 곱 : " + calculator.multiTwoNumber(10 , 5));
        System.out.println("10과 20의 나눈 후 몫 : " + calculator.divideTwoNumber(10 , 5));

        /* Q1. 다음 조건을 만족하는 RandomMaker 클래스와 Application01 을 작성하세요.
         *  Math 클래스의 random() 메소드를 활용하여 난수를 만들고 반환하는 메소드를 정의해 봅니다.
         *
         *  RandomMaker 클래스
         *   - generate() : int                          — 1 ~ 100 사이의 정수 난수를 반환
         *   - generateInRange(int min, int max) : int   — min ~ max 사이의 정수 난수를 반환
         *
         *  Application01 클래스
         *   - main 에서 RandomMaker 인스턴스를 생성한 뒤,
         *     ① 1~100 난수 1개를 출력 (generate() 호출)
         *     ② 50~60 난수 1개를 출력 (generateInRange(50, 60) 호출)
         *
         * -- 출력 예시 -- (난수이므로 실행마다 결과가 다름)
         * 1 ~ 100 난수 : 73
         * 50 ~ 60 난수 : 54
         * */
        RandomMaker randomMaker = new RandomMaker();
        System.out.println("1 ~ 100 난수 : " + randomMaker.generate());
        System.out.println("50 ~ 60 난수 : " + randomMaker.generateInRange(50 ,10));


        /* Q2. Math 클래스의 static 메소드를 활용해 다음 결과를 출력하세요.
         *  단, Math 클래스의 메소드들은 모두 static 이므로 인스턴스 생성 없이 사용할 수 있습니다.
         *
         *   - Math.max(20, 35)
         *   - Math.min(20, 35)
         *   - Math.abs(-17)
         *   - Math.pow(2, 10)   ← 결과는 double 형
         *   - Math.sqrt(81)     ← 결과는 double 형
         *
         * -- 출력 예시 --
         * max(20, 35) : 35
         * min(20, 35) : 20
         * abs(-17) : 17
         * pow(2, 10) : 1024.0
         * sqrt(81) : 9.0
         * */

        System.out.println("max(20, 35) : " + Math.max(20,35));
        System.out.println("min(20, 35) : " + Math.min(20,35));
        System.out.println("abs(-17) : " + Math.abs(-17));
        System.out.println("pow(2, 10) : " + Math.pow(2,10));
        System.out.println("sqrt(81) : " + Math.sqrt(81));

        /* Q1. Scanner 를 이용한 대화형 사칙연산 계산기를 만드세요.
         *  두 정수와 연산 기호(+, -, *, /)를 입력 받아 결과를 출력합니다.
         *  단,
         *   - 0 으로 나누는 경우 "0 으로 나눌 수 없습니다." 를 출력 후 종료
         *   - 위 4가지 외 연산 기호가 입력되면 "지원하지 않는 연산입니다." 를 출력 후 종료
         *
         * -- 입력 예시 --
         * 첫 번째 정수 : 12
         * 두 번째 정수 : 4
         * 연산 기호(+, -, *, /) : /
         *
         * -- 출력 예시 --
         * 12 / 4 = 3
         * */

        Scanner sc = new Scanner(System.in);
        System.out.print("첫 번째 정수 :");
        int num1 = sc.nextInt();
        System.out.println("num1 : " + num1);

        System.out.print("두 번째 정수 :");
        int num2 = sc.nextInt();
        System.out.println("num2 : " + num2);

        System.out.print("연산 기호(+, -, *, /) : ");
        char ch = sc.next().charAt(0);
        System.out.println("ch : " + ch);

        int result = 0;

        switch (ch){
            case '+' : result =num1 + num2;
                break;
            case '-' : result = num1 - num2;
                break;
            case '*' : result = num1 * num2;
                break;
            case '/' :
                if(num2 == 0){
                    break;
                }else{
                    result = num1 / num2;
                    break;
                }
            default:
                System.out.println("지원하지 않는 연산입니다.");
                return;
        }
        System.out.printf("%d %c %d = %d" ,num1 ,ch , num2 , result);
        System.out.println("");

        /* Q2. Scanner 의 next() 와 nextLine() 의 차이를 직접 체험해보는 문제입니다.
         *  사용자에게 다음 정보를 차례로 입력 받아 그대로 출력하세요.
         *
         *   ① 정수 한 개 (nextInt 사용)
         *   ② 이름 한 줄 (nextLine 사용. 공백을 포함할 수 있음)
         *   ③ 한 단어로 된 좋아하는 색 (next 사용)
         *
         *  단, nextInt() 다음에 nextLine() 을 호출하면
         *  엔터(개행 문자)가 그대로 남아있어 의도치 않게 빈 문자열이 입력되는 문제가 있습니다.
         *  이 문제를 해결하려면 nextInt() 호출 직후에 sc.nextLine() 을 한 번 더 호출해
         *  남아있는 개행을 비워줘야 합니다.
         *
         * -- 입력 예시 --
         * 나이를 입력하세요 : 25
         * 이름을 입력하세요 : 홍 길동
         * 좋아하는 색을 한 단어로 입력하세요 : 파랑
         *
         * -- 출력 예시 --
         * 나이 : 25
         * 이름 : 홍 길동
         * 좋아하는 색 : 파랑
         * */
        System.out.print("나이를 입력하세요 : ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("이름을 입력하세요 : ");
        String name = sc.nextLine();

        System.out.print("좋아하는 색을 한 단어로 입력하세요 : ");
        String color = sc.next();

        System.out.println("나이 : " + age);
        System.out.println("이름 : " + name);
        System.out.println("좋아하는 색 : " + color);

    }
}
