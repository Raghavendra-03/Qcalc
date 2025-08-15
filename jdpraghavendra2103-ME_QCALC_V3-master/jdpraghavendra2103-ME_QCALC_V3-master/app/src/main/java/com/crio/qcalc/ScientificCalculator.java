package com.crio.qcalc;

public class ScientificCalculator {

    public double squareOf(double num) {
        return num * num;
    }

    public double cubeOf(double num) {
        return num * num * num;
    }

    public double powerOf(double base, double exponent) {
        return Math.pow(base, exponent);
    }

    public double squareRoot(double num) {
        return Math.sqrt(num);
    }

    public int modulo(int dividend, int divisor) {
        return dividend % divisor;
    }

    public double modulo_double(double dividend, double divisor) {
        return dividend % divisor;
    }

    public static void main(String[] args) {
        ScientificCalculator calc = new ScientificCalculator();

        double cubeResult = calc.cubeOf(4.0);
        System.out.println("Cube of 4.0 = " + cubeResult);

        double squareResult = calc.squareOf(3.0);
        System.out.println("Square of 3.0 = " + squareResult);

        double powerResult = calc.powerOf(2.0, 3.0);
        System.out.println("2 raised to power 3 = " + powerResult);

        double sqrtResult = calc.squareRoot(25.0);
        System.out.println("Square root of 25.0 = " + sqrtResult);

        int intMod = calc.modulo(10, 3);
        System.out.println("10 % 3 = " + intMod);

        double doubleMod = calc.modulo_double(10.5, 3.2);
        System.out.println("10.5 % 3.2 = " + doubleMod);
    }
}
