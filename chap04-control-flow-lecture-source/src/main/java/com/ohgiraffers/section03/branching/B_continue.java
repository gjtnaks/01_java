package com.ohgiraffers.section03.branching;

public class B_continue {

    /*
    * continue : 다음 반복으로 넘어가기
    * */

    public void testSimpleContinueStatement1(){
        for (int i = 0; i < 10; i++) {
            if(i%2 == 0) continue;
            System.out.println("i = " + i);
        }
    }
    /**
     * 1~ 100까지 출력하기
     */
    public void testSimpleContinueStatement2(){
        for (int i = 0; i <= 100 ; i++) {
            if(i%4 == 0 || i%5 == 0) continue;
            System.out.println("i = " + i);
        }
    }



    /** 인접한 반복문 continue 여부 확인하기
     */
    public void testSimpleContinuesStatement2(){

        for (int i = 2; i < 10; i++) {
            if(i == 5) continue;
            System.out.println( i +"단 수행하기");
            for (int j = 1; j < 10 ; j++) {
                if(i == 5) continue;
                System.out.printf("%d * %d = %d\n",i,j,i*j);

            }
            System.out.println();
        }

    }

    /** 충첩 반복문 내에서 continue 문 사용 시 이름을 지정하면
     * 같은 이름의 for 문까지 jump 하여 넘어가게 할 수 잇다
     */

    public void testJumpContinue(){
        label : // for(;;)에 대한 이름 지정
        for (;;){ //무한 반복(무한 루프)
            for (int i = 0; i < 10 ; i++) {
                System.out.println(i);
                if(i == 5) continue label;
            }

        }
    }
}
