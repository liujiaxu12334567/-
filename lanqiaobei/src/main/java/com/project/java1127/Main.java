package com.project.java1127;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long sum = 0;
        int prev = 0;
        for (int i = 0; i < n; i++) {
            int cur = sc.nextInt();
            if (cur > prev) {
                sum += cur - prev;
            }
            prev = cur;
        }
        System.out.println(sum > 0 ? sum - 1 : 0);
    }
}
