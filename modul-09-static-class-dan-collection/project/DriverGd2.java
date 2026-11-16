package com.week9.Guided.gd2;

public class DriverGd2 {
    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            if (i % 2 == 0) {
                CounterMachine.count();
            }
        }
        System.out.println(CounterMachine.counter);
    }
}
