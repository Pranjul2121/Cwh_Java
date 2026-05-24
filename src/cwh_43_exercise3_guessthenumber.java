//import java.util.Scanner;
//import java.util.Random;
//
//class Game {
//    private int userInput;
//    private int randomnumber;
//    private int noOfGuesses=0;
//
//    Game() {
//        Random random = new Random();
//        randomnumber = random.nextInt(100) + 1;
//    }
//
//    int getNoOfGuesses() {
//        return noOfGuesses;
//    }
//
//    void setNoOfGuesses(int guesses) {
//        this.noOfGuesses = guesses;
//    }
//
//    void takeUserInput() {
//        System.out.println("Enter your guess (1-100):");
//        Scanner sc = new Scanner(System.in);
//        this.userInput = sc.nextInt();
//
//    }
//
//    boolean isCorrectNumber() {
//        noOfGuesses++;
//        if (userInput == randomnumber) {
//            System.out.println("🎉 Correct! You guessed the number in " + noOfGuesses + " attempts." + "It was " + randomnumber + " Brilliant BABYY");
//            return true;
//        } else if (userInput < randomnumber) {
//            System.out.println("Too low!");
//        } else {
//            System.out.println("Too high!");
//        }
//        return false;
//    }
//}
//
//public class cwh_43_exercise3_guessthenumber {
//    public static void main(String[] args) {
////        DESCRIPTION ********************************************************************
////        create a class game,which allows a user to play "Guess the number" game once
////        Game should have the following methods:
////        Constructor to generate the random number
////                takeUserInput() to take a user input of number
////                isCorrectNumber() to detect whether the number entered by the user is true
////                getter and setter for noOfGuesses
////                use Properties such as noOfGuesses(int),etc to get this task done!
//
//        Game g = new Game();
//        boolean b = false;
//        while (!b) {
//            g.takeUserInput();
//            b = g.isCorrectNumber();
//        }
//
//
//    }
//}
