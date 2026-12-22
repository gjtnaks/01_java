package org.ohgiraffers.section01.method;

public class Application4 {
    public static void main(String[] args) {
        Application4 application4 = new Application4();

        //매서드 호출
        System.out.println(application4.testMethod());
        //매서드 호출 후 종로될 떄
        //return에 작성된 값이 호출구문이 작성된 곳으로 돌아옴
        int result = application4.testMethod();
        System.out.println(result);
        /* 매서드 호출시 값 전달하고 리턴값 돌려 받기 */
        int result2 = (int)application4.twoNumberSum(10.2,4.8);
        System.out.println(result2);

        System.out.println(application4.twoNumberSum(10.2,4.8));
    }
    // 리턴 타입 (반환형)
    // - void : 리턴할 값이 없음
    // - 기본 자료형 : 반환할 값이 있다 그 타입으로 ,
    //               매서드가 종료되고 호출한 곳으로 돌아갈 때 기본 자료형 값을 들고 돌아감
    // - String  : 매서드가 종료되고 호출한 곳으로 돌아 갈떄
    //             String를 들고 돌아감
    public int testMethod(){

        //return 들고 돌아갈 값 필수;
        return 1234;
    }

    /**
     * 전달 받은 두 실수를 더해서 반환하는 매서드
     * @param num1
     * @param num2
     * @return
     */
    public double twoNumberSum(double num1, double num2){

        double num3 = num1 + num2;

        return num3;
    }
}
