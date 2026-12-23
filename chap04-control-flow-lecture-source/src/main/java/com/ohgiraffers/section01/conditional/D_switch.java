package com.ohgiraffers.section01.conditional;

import java.util.Scanner;

public class D_switch {
    /*
    * switch(식) {

		case 비교값1 :
						비교값1과 일치하는 경우 실행할 구문;
						break;
		case 비교값2 :
						비교값2와 일치하는 경우 실행할 구문;
						break;
		default :
						case에 모두 해당하지 않는 경우 실행할 구문;
						break;
       }
    * */

    // 식 : 정수 or 문자 or 문자열 결과가 반환되는 변수 또는 연산식
    //break; : switch 구문의 수행을 멈추는 키워드

    /* switch 사용법 */
    public void testSimpleSwitchStatement(){
        Scanner sc = new Scanner(System.in);
        System.out.print("첫 번째 정수 : ");
        int num1 = sc.nextInt();
        System.out.print("두 번째 정수 : ");
        int num2 = sc.nextInt();

        System.out.print("연산 기호 입력 :");
        char ch = sc.next().charAt(0);

        int result = 0; // 연산 결과 저장용 변수=
        switch (ch){
            case '+' : result = num1 + num2; break;
            case '-' : result = num1 - num2; break;
            case 'X' :
            case 'x' :
                System.out.println("x 선택"); //break가 없다면 다음 case로 이동
            case '*' : result = num1 * num2; break;
            case '/' : result = num1 / num2; break;
            case '%' : result = num1 % num2; break;
            default: System.out.println("잘못된 연산자 입니다");
            return; //매서드를 끝내고 돌아감 // early return(매서드를 중간에 리턴 시킴)

        }

        System.out.printf("%d %c %d = %d",num1, ch,num2,result );
        // %d == decimal(10진수)
        // #c == character(문자 char)
        // \n == 개행문자(엔터)
    }
    /* java 14 버전에 추가된 case 작성 방식 <- 쓰레기 */
    public void improveSimpleSwitchStatement(){
        Scanner sc = new Scanner(System.in);
        System.out.print("첫 번째 정수 : ");
        int num1 = sc.nextInt();
        System.out.print("두 번째 정수 : ");
        int num2 = sc.nextInt();

        System.out.print("연산 기호 입력 :");
        char ch = sc.next().charAt(0);

        int result = switch (ch){
            case '+' -> num1 + num2;
            case '-' -> num1 - num2;
            case 'X','x','*' -> num1 * num2;
            case '/' -> num1 / num2;
            case '%' -> num1 % num2;
            default -> {
                System.out.println("잘못된 연산자 입니다");
                yield 0;
            }
        };

        System.out.printf("%d %c %d = %d",num1, ch,num2,result );
        // %d == decimal(10진수)
        // #c == character(문자 char)
        // \n == 개행문자(엔터)
    }
}
