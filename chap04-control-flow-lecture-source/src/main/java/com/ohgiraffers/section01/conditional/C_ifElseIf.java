package com.ohgiraffers.section01.conditional;

import java.util.Scanner;

public class C_ifElseIf {
    public void testIfElseIfStatement(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("학생이름 : ");
        String name = scanner.nextLine();

        System.out.print("학생 성적 :");
        int score = scanner.nextInt();


        String grade = ""; //q비어있는 문자열 선언, 여기에 등급 저장할 예정

        if(score >= 90){
            grade = "A";
        }else if(score >= 80){
            grade = "B";
        }else if(score >= 70){
            grade ="C";
        }else if(score >= 60){
            grade ="D";
        }else if(score >= 50){
            grade ="F";
        }else if(score >= 40){
            grade ="버러지";
        }else if(score >= 30){
            grade ="쓰레기;";
        }else if(score >= 20){
            grade ="소각";
        }
        System.out.println("name = " + name);
        System.out.println("score = " + score);
        System.out.println("grade = " + grade);
    }
    /* 중첩 if - A+ , B+ , C+ ,D+ 추가*/
    public void testNestedIfElseIfStatement(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("학생이름 : ");
        String name = scanner.nextLine();

        System.out.print("학생 성적 :");
        int score = scanner.nextInt();


        String grade = ""; //q비어있는 문자열 선언, 여기에 등급 저장할 예정

        if(score >= 90){
            grade = "A";
            if(score >= 95) grade += "+";

        }else if(score >= 80){
            grade = "B";
            if(score >= 85) grade += "+";
        }else if(score >= 70){
            grade ="C";
            if(score >= 75) grade += "+";
        }else if(score >= 60){
            grade ="D";
            if(score >= 65) grade += "+";
        }else if(score >= 50){
            grade ="F";
        }else if(score >= 40){
            grade ="버러지";
        }else if(score >= 30){
            grade ="쓰레기;";
        }else if(score >= 20){
            grade ="소각";
        }
        System.out.println("name = " + name);
        System.out.println("score = " + score);
        System.out.println("grade = " + grade);
    }
}
