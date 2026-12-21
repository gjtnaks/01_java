package com.ohgiraffers.section01.literal;

import jdk.swing.interop.SwingInterOpUtils;

public class Application2 {
    public static void main(String[] args) {
        /* ctrl + shift + / : 범위 주석 자동완성 */

        /* 값을 연산하여 결과 출력하기
        *  이 때 , 값의 결과는 연산에 사용된 값에 형태 혹은
        *  연산자의 종류에 따라 달라진다.
        * */

        /* 1. 숫자와 숫자 연산 */
        System.out.println("=== 정수와 정수 ===");
        System.out.println(123 + 456);      // 579      (정수)
        System.out.println(123l + 1.23f);   //124.23    (정수)
        System.out.println(123 - 23);       //100       (정수)
        System.out.println(123 * 10);       //1230      (정수)
        System.out.println(123 / 10);       //12        (정수)
        System.out.println(123f / 10);      //12.3      (정수)

        // %(modulo , mod) : 나머지 연산
        System.out.println(123 % 10);       //3         (정수)

        /* 컴퓨터의 값 처리 원칙
        *  - 깉은 타입(형식)끼리만 연산가능
        *  - 깉은 타입 연산의 결과는 꼭 같은 타입만 된다*/

        /* 2. 실수와 실수 연산*/
        System.out.println("=== 실수와 실수 ===");
        System.out.println(1.23 + 1.23);
        System.out.println(1.23 - 0.5);
        System.out.println(1.23 * 0.5);
        System.out.println(1.23 / 0.5);
        System.out.println(1.23f % 1.0);
        /* java에서 실수 (float, double0 실제 딱 떨어지는 값이 아닌 근사치*/

        /* 3. 정수와 실수 연산*/
        System.out.println("=== 정수와 실수 ===");
        System.out.println();
        System.out.println(123 + 0.5);
        System.out.println(123 - 0.5);
        System.out.println(123  * 0.5);
        System.out.println(123 / 0.5);

        /* 4. 문자와 문자 연산*/
        System.out.println("=== 문자와 문자 ===");
        System.out.println('a' + 0);  //97(정수) == '' 문자는 정수로 저장됨을 확인
        System.out.println('a' + 'b');
        System.out.println('a' - 'b');
        System.out.println('a' + 'b');
        System.out.println('b' / 'a');
        System.out.println('b' % 'a');

        /* 5. 문자와 정수 */
        System.out.println("=== 문자와 정수 ===");
        System.out.println('A' + 0);
        System.out.println('A' + 1);
        System.out.println('A' - 3);
        System.out.println('A' * 3);
        System.out.println('A' / 3);
        System.out.println('A' % 3);

        /* 6. 문자와 실수 */
        System.out.println("=== 문자와 실수 ===");
        System.out.println('b' + 1.0);
        System.out.println('b' - 1.0);
        System.out.println('b' * 2.0);
        System.out.println('b' / 1.5);
        System.out.println('b' % 1.5);

        /* 7. 문자열과 문자열 연산
        * - 문자열A + 문자열B = 문자열A문자열B (이어쓰기 + 연산) 형태가 된다
        * - 나머지 산술 연산자 (-, +, *, /) 연산 불가 (오류)
        * */
        System.out.println("=== 문자열과 문자열 ===");
        System.out.println("Hello" + "World");
//        System.out.println("Hello" - "World");
//        System.out.println("Hello" * "World");
//        System.out.println("Hello" / "World");
//        System.out.println("Hello" % "World");

        /* 8. 문자열과 다른 리터럴 연산
        *  - '+' 연산에 문자열이 포함되면 최종 결과는 무조건 문자열
        * */
        System.out.println("=== 문자열과 다른 리터럴 ===");
        System.out.println("apple" + 123);
        System.out.println(123 + "blue");
        System.out.println("banana" + 'A');
        System.out.println("monkey" + false);

        /* 9. 논리 값의 연산 */
        System.out.println("=== 문자와 실수 ===");
//        System.out.println(true + true );
        System.out.println(true == false );
    }
}
