package com.crio.qcalc;
public class Debug {
    public static void main(String[] args) {
        int val1 = 10;
        int val2 = 20;
        int result = sum(val1, val2);
        System.out.println(result);
        String message = "Hi All";
        printData(message);
        System.out.println("Execution Done");
    }
    
    public static int sum(int num1, int num2) {
        int output = num1 + num2;
        System.out.println(output);
        return output;
    }
    
    public static void printData(String data) {
        System.out.println(data);
    }
    
    
}