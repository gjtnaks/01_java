package com.ohgiraffers.section02.looping;

import java.util.Scanner;

public class A_for {
    /*
    * for((1)초기식 ; (2) 조건식 ; (4) 증감식){
    *   (3) 조건식이 true일 때 반복 수행할 구문
    * }
    * 
    * 실행 순서 : 
    *  1회전 : 1 -> 2 (true 일경우)-> 3 -> 4
    *  2회전 이후  : 2(true 일경우) -> 3 -> 4 
    * * 조건식이 false가 되는 순간 반복 종료
    * 
    * */
    
    public void testSimpleForStatement(){
        //1~10까지 차례대로 출력
        for(int i = 1 ; i < 11 ; i++){
            System.out.println("출력 = " + ++i);
        }
    }

    /* 로또번호 6개 생성 */
    public void testForExample1(){
        for(int i= 0 ; i < 6 ; i++){

            int num = (int)(Math.random()*45)+1;
            System.out.println( (i+1)+"번째 당첨번호 = " + num);
        }

    }

    public void testForExample2(){
        int num = 0;
        for(int i = 1 ; i <= 100 ;i++){
            //num = num +1
            num += i; //1~100까지 합
        }
        System.out.println("1~100까지의 합은 = " + num);

    }
    /* 1 부터 입력된 값까지의 합*/
    public void testForExample3(){
        int num = 0;
        Scanner sc = new Scanner(System.in);
        System.out.print("정수 값을 입력하세요 : ");
        int inputInt = sc.nextInt();

        for(int i = 1 ; i <= inputInt ;i++){
            //num = num +1
            num += i; //1~100까지 합
        }
        System.out.println("1 ~ 입력된 숫자(inputInt)까지의 합은 = " + num);

    }

    /* 사용자로 부터 2개의 값을 입력밭아
    * 둘중 작은 값 이상 큰값 이하까지의 합 구하기*/
    public void testForExample4(){
        int num = 0;
        Scanner sc = new Scanner(System.in);
        System.out.print("첫번째 정수 값을 입력하세요 : ");
        int inputInt1 = sc.nextInt();

        System.out.print("첫번째 정수 값을 입력하세요 : ");
        int inputInt2 = sc.nextInt();

        int maxInt = 0;
        int minInt = 0;
        if(inputInt1 > inputInt2){
            maxInt = inputInt1;
            minInt = inputInt2;
        }else{
            minInt = inputInt1;
            maxInt = inputInt2;
        }

        for(int i = minInt ; i <= maxInt ;i++){
            //num = num +1
            num += i; //1~100까지 합
        }
        System.out.println("입력된 최소값 = " + minInt + " 입력된 최대값 =" + maxInt + " 최소값 ~ 최대값 모든 합계" + num);

    }
    //최대 최소 구하기 - 방법 2 (Java API - Math
    public void testForExample5(){
        int num = 0;
        Scanner sc = new Scanner(System.in);
        System.out.print("첫번째 정수 값을 입력하세요 : ");
        int inputInt1 = sc.nextInt();

        System.out.print("첫번째 정수 값을 입력하세요 : ");
        int inputInt2 = sc.nextInt();

        int maxInt = Math.max(inputInt1 ,inputInt2);
        int minInt = Math.min(inputInt1 ,inputInt2);

        for(int i = minInt ; i <= maxInt ;i++){
            //num = num +1
            num += i; //1~100까지 합
        }
        System.out.println("입력된 최소값 = " + minInt + " 입력된 최대값 =" + maxInt + " 최소값 ~ 최대값 모든 합계" + num);

    }

    public void testForExample6(){
        int num = 0;
        Scanner sc = new Scanner(System.in);
        System.out.print("첫번째 정수 값을 입력하세요 : ");
        int inputInt1 = sc.nextInt();

        System.out.print("첫번째 정수 값을 입력하세요 : ");
        int inputInt2 = sc.nextInt();

        int maxInt = Math.max(inputInt1 ,inputInt2);
        int minInt = Math.min(inputInt1 ,inputInt2);

        for(int i = minInt ; i <= maxInt ;i++){
            //num = num +1
            num += i; //1~100까지 합
        }
        System.out.println("입력된 최소값 = " + minInt + " 입력된 최대값 =" + maxInt + " 최소값 ~ 최대값 모든 합계" + num);

    }

}
