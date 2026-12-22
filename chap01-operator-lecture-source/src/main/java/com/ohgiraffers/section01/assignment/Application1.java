package com.ohgiraffers.section01.assignment;

public class Application1 {
    public static void main(String[] args) {
        /* 대입 연산자 (A = B)
        *  - B를 A에 대입하는 연산자
        *
        *  복합 대입 연산자 (A += B) == (A = A + B)
        *  - A의 이전 값에 B 값을 산술 연산한 후
        *  결과를 다시 A에 대입
        * */

        int inum = 12; //대입 연산자
        System.out.println("inum = " + inum);
        inum += 3;
        System.out.println("inum = " + inum);
        inum -= 5;
        System.out.println("inum = " + inum);
        inum *=2;
        System.out.println("inum = " + inum);
        inum /= 6;
        System.out.println("inum = " + inum);
        inum %= 2;
        System.out.println("inum = " + inum);
    }
}
