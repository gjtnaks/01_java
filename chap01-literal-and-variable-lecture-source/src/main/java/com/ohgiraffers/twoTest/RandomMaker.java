package com.ohgiraffers.twoTest;

import java.util.Random;

public class RandomMaker {
    Random random = new Random();

    public int generate() {
        int result = random.nextInt(100) + 1;
        return result;
    }

    public int generateInRange(int min, int max) {
        int result = random.nextInt(max - min +1) + min;
        return result;
    }
}
