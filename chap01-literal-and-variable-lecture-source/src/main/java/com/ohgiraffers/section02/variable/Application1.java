package com.ohgiraffers.section02.variable;

public class Application1 {
    public static void main(String[] args) {
        /* 변수 선언
        *  - 메모리에 값을 저장할 공간을 할당하고 이름을 붙임
        *  - 자료형 : 변수 할당 시 할당될 크기와 저장할 데이터의 형식을 지정
        *
        *  - [작성법]
        *    자료형 변수명;
        * */

        /* 기본 자료형 (primitive type)*/

        /* 정수형 */
        byte bnum;          //1byte  8 bit
        short snum;         //2byte  16bit
        int inum;           //4byte, 정수 기본형  integer 32 bit
        long lnum;          //8byte  64bit

        /* 실수형 */
        float fnum;         //4byte
        double dnum;        //8byte

        /* 문자형 */
        char ch;            //2byte

        /* 논리형 */
        boolean isTrue;     //1byte

        /* 문자열  - 참조 자료형 */
        String str;

        /* 2. 변수 값 대입
        *  - 선언(할당0된 변수에 값을 집어 넣는 것
        *  - 대입 연산자 (=) 사용
        *  - A = B -> B를 A 변수에 대입하겠다
        *
        *  - 초기화 : 선언된 변수에 최초로 값을 대입하는 것
        * */

        bnum = 1;
        snum = 2;
        inum = 4;
        lnum = 8l;

        fnum = 1.0f;
        dnum = 8.0;

        ch = 'a';

        isTrue = true;

        str = "Hello World";

        /* 3.변수 사용*/
        System.out.println("bnum = " + bnum );
        System.out.println("snum = " + snum );
        System.out.println("inum = " + inum );
        System.out.println("lnum = " + lnum );
        System.out.println("fnum = " + fnum );
        System.out.println("dnum = " + dnum );
        System.out.println("ch = " + ch );
        System.out.println("isTrue = " + isTrue );
        System.out.println("str = " + str );

    }
}
