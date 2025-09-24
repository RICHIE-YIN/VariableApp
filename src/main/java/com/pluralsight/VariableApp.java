package com.pluralsight;

public class VariableApp {
    public static void main(String[] args) {

//        Question 1:
//        declare variables here
//        then code solution
//        then use System.out.println() to display results
//        ex: System.out.println("The answer is " + answer);

//        REPEAT FOR NEXT EXCERCISE

        String favColor = "Black";
        int yearStarted = 2025;
        String middleInitial = "S";
        boolean hasPets = false;
        String message = "Have a good day";

        System.out.println(message + hasPets + favColor + middleInitial + yearStarted);

        int daysInWeek = 7;
        double coffee = 4.99;
        String favLetter = "R";
        boolean isRaining = false;

        System.out.println("Raining is " + isRaining + ". There are " + daysInWeek + " and my favorite letter is " + favLetter + ". I went to buy coffee today and the price was " + coffee);
    }
}
