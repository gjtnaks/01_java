package com.ohgiraffers.section03.branching;

public class A_break {
    /* 분기문 : 반복문 (for , while) 수행 중 멈추거나
    *          다음 반복으로 넘어가게 하는 구문
    * */

    /** break(반복문 종료) 사용 확인
     * - break는 가장 인접한 반복문을 멈춤
     * */
    public void testSimpleBreakStatement(){
        int sum = 0; //합계 누적용 변수 선언 및 초기화

        int i = 1;

        while(true){
            sum +=i;
            i++;
            if(i > 100) break;

        }
        System.out.println("sum = " + sum);
    }

    /** 인접한 반복문 break 여부 확인하기
     */
    public void testSimpleBreakStatement2(){

        for (int i = 2; i < 10; i++) {
            if(i > 6) break;
            System.out.println( i +"단 수행하기");
            for (int j = 1; j < 10 ; j++) {
                if(i > 6) break;
                System.out.printf("%d * %d = %d\n",i,j,i*j);

            }
            System.out.println();
        }

    }

    /** 충첩 반복문 내에서 break 문 사용 시 이름을 지정하면
     * 같은 이름의 for 문까지 jump 하여 멈추게 할 수 잇다
     * label 명은 아무거나 작성해도 동작한다 한글또한 그 후 : 를 꼭 붙이자
     */
    public void testJumpBreak(){
        end : // for(;;)에 대한 이름 지정 이걸 쓰는대가 있어?
        for (;;){ //무한 반복(무한 루프)
            for (int i = 0; i < 10 ; i++) {
                System.out.println(i);
                if(i == 5) break end;
            }

        }
    }


}
