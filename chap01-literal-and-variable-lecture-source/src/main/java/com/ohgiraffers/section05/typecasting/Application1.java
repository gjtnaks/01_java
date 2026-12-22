package com.ohgiraffers.section05.typecasting;

public class Application1 {
    public static void main(String[] args) {
        /* 자동 형변환  
        *   - 서로 다른 자료형의 연산 수행 시 컴파일러가 자동으로
        *     값의 범위가 '작은' 자료형을 "큰" 자료형으로 변환하는 것
        *  */
        
        int inum1 = 10;
        long lnum1 = inum1; // 10 -> 10L 변환되어 대입
        System.out.println("lnum1 = " + lnum1);

        int inum2 = 20;
        long lnum2 = 100l;
        long result2 = lnum2 + inum2; //자료형을 int로 줄경우 값이 long 여서 형오류가 뜬다
                                //20+100l -> 20l + 100l = 120l
        int inum3 = 100;
        float fnum3 = 1.5f;
        float result3 = inum3 + fnum3;
        //100+ 1.f -> 100.0f +1.5f = 101.5f
        System.out.println("result3 = " + result3);
        
        /* long(8byte) -> float(4byte) 확인 */
        long lnum4 =200l;
        float fnum4 = lnum4;
        
        /* char -> int 확인*/
        char ch5 = '가';
        int inum5 = ch5;
        System.out.println("inum5 = " + inum5);


        /* boolean은 논리형으로써 숫자 타입의 형변환 규칙에서 제외된다 */

        
    }
}
