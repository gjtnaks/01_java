package com.ohgiraffers.twoTest;

public class Calculator {
    public void sumTwoNumber() {
        System.out.println("메소트 호출 확인");
    }

    public int sumTwoNumber(int a, int b) {
        return a + b;
    }

    public int minusTwoNumber(int a, int b) {
        return a - b;
    }

    public int multiTwoNumber(int a, int b) {
        return a * b;
    }

    public int divideTwoNumber(int a, int b) {
        return a / b;
    }
}
