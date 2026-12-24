package com.ohgiraffers.section02.looping;

import java.util.Scanner;

public class B_nestedFor {
    public void testForExample1(){
        for(int row = 0; row < 3 ; row++){

            for(int col = 1; col <= 4 ; col++){
                System.out.print(col);
            }
            System.out.println();
        }

    }
    /*4321
    * 4321
    * 4321
    * */
    public void testForExample2(){

        for(int row = 0; row < 3 ; row++){

            for(int col = 4; col > 0 ; col--){
                System.out.print(col);
            }
            System.out.println();
        }

    }

    public void printGuguDan(){
        System.out.println("구구단을 시작한다");
        for(int i = 2 ; i < 10 ; i++){
            System.out.println(i + "단 시작");
            for (int j = 1 ; j < 10 ; j++){
                System.out.printf("%d * %d = %d\n", i , j ,i*j);
            }
            System.out.println();


        }
        System.out.println("구구단이 종료되었다");
    }

    public void printTriangleStar(){

        Scanner sc = new Scanner(System.in);
        System.out.print("정수를 입력 하시오 : ");
        int inputNum = sc.nextInt();
        int tempNum = inputNum;
        for(int i = 1 ; i <= inputNum ; i++,tempNum--){
            String str = "";
            for (int j = tempNum ; j > 0 ; j--){
                str += "*";
            }

            System.out.println(str);
        }
    }

    public void printTriangleStar2(){

        Scanner sc = new Scanner(System.in);
        System.out.print("정수를 입력 하시오 : ");
        int inputNum = sc.nextInt();
        int tempNum = inputNum;
        for(int i = 1 ; i <= inputNum ; i++,tempNum--){
            String str = "";
            for (int j = tempNum ; j > 0 ; j--){
                str += "*";
            }

            System.out.println(str);
        }
    }

    public void printPyramidStar(){

        Scanner sc = new Scanner(System.in);
        System.out.print("1 이상의 홀수를 입력 하시오 : ");
        int inputNum = sc.nextInt();
        if(inputNum % 2 == 1 && inputNum != 1) {
            int pyramidLine = inputNum / 2 + 1;
            for (int i = 1; i <= pyramidLine; i++) {
                String str = ""; // 피라미드 그리기

                // 피라미드 빈공간 " " 을 넣을것
                for (int j = (pyramidLine -i) ; j > 0 ; j--) {
                    str += " ";
                }

                //피라미드 * 를 넣는곳
                for (int j = 0 ; j < i*2 -1; j++) {
                    str += "*";
                }
                System.out.println(str);
            }
        }else{
            if(inputNum == 1){
                System.out.println("1을 입력하셨습니다");
            }else{
                System.out.println("홀수가 아닙니다");
            }
        }
    }
}
