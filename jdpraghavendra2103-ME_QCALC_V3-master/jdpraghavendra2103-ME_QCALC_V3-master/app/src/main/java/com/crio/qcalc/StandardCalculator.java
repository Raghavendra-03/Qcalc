package com.crio.qcalc;

public class StandardCalculator {
    private int result;
    public int getResult(){
        return result;
    }
    private void setResult(int result){
         this.result=result;
    }
    
    public void add(int num1, int num2){
        int output = num1 + num2;
        setResult(output);
        
       
    }
    
    public void clearResult() {

    result = 0;

    }  
            
    public void printResult(){

    System.out.println("Standard Calculator Result:"+ getResult());

    }




    public void subtract(int num1, int num2){
        int output = num1 - num2;
        setResult(output);
        
    }


    public void multiply(int num1, int num2){
        int output = num1 * num2;
        setResult(output);
        
    }


    public void divide(int num1, int num2){
        int output = num1 / num2;
        setResult(output);
        
    }


    public static void getVersion(){
        
        System.out.println("Standard Calculator 1.0");

    }
    public static void main(String[] args) {
        StandardCalculator calc = new StandardCalculator();
        calc.add(4,5);
        calc.subtract(4,5);
        calc.multiply(4,5);
        calc.divide(4,5);
        calc.getResult();
        System.out.println(new App().getGreeting());
    }




}