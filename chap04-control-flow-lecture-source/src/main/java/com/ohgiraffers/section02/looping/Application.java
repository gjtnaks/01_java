package com.ohgiraffers.section02.looping;

import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
//        A_for a_for = new A_for();
//        a_for.testSimpleForStatement();
//        a_for.testForExample1();
//        a_for.testForExample2();
//        a_for.testForExample3();
//        a_for.testForExample4();

//        B_nestedFor b_nestedFor = new B_nestedFor();
//        b_nestedFor.testForExample1();
//        b_nestedFor.testForExample2();
//        b_nestedFor.printGuguDan();
//        b_nestedFor.printTriangleStar();
//        b_nestedFor.printPyramidStar();

        C_while c_while = new C_while();
//      c_while.testSimpleWhileStatement();
//      c_while.testWhileExample1();
//      c_while.testDoWhileExample1();

        /* switch + do ~ while */
        Scanner sc = new Scanner(System.in);
        int input = 0;

        do {
            System.out.println("==== while 예시 선택 메뉴 =====");
            System.out.println("1. testSimpleWhileStatement()");
            System.out.println("2. testWhileExample1()");
            System.out.println("3. testDoWhileExample1()");
            System.out.println("0. 종료");
            System.out.print("메뉴 번호 입력 >> ");
            input = sc.nextInt();

            switch (input){
                case 1 : c_while.testSimpleWhileStatement();
                    break;
                case 2 : c_while.testWhileExample1();
                    break;
                case 3 : c_while.testDoWhileExample1();
                    break;
                case 0 :
                    System.out.println("프로그램을 종료합니다");
                    break;
                default:
                    System.out.println("선택 번호에서 입력해주시기 바랍니다");
            }


        }while (input != 0);
    }
}
