package org.ohgiraffers.section02.package_and_import;

public class Application1 {
    public static void main(String[] args) {
        org.ohgiraffers.section01.method.Calculator calculator = new org.ohgiraffers.section01.method.Calculator();
        System.out.println("add : " + calculator.add(5,3));
        System.out.println("minus : " + calculator.minus(5,3));
    }
}
