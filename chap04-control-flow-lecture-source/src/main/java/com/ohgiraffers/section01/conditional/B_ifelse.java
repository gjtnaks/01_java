package com.ohgiraffers.section01.conditional;

import java.util.Scanner;

public class B_ifelse {

    public void testSimpleIfElseStatement() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("정수 하나 입력 :");
        int input = scanner.nextInt();

        /* 홀짝 판별 */
        if (input % 2 == 0) {
            System.out.println("짝수");
        } else {
            System.out.println("홀수");
        }
    }

    //주석으로도 내용 전달만 하면....
    public void testNestedIfElseStatement() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("정수 하나 입력 :");
        int input = scanner.nextInt();

        /* 홀수, 짝수 , 0 판별 */
        if (input % 2 == 0) {
            if (input == 0) {
                System.out.println(" 0 입니다");
            } else {
                System.out.println("짝수");
            }
        } else {
            System.out.println("홀수");
        }
    }
}
