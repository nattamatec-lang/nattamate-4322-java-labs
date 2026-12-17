package chaibanjongwat.nattamate.lab4;

import java.util.Scanner;

public class NumberGuessingMethodGame {

    static final int MIN = 1;
    static final int MAX = 20;
    static int answer;
    static int guess;
    static int NUM_TRIES = 5;
    static boolean win = false;
    static int count = 1;

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int answer = genAnswer(args);
        playGame(args);
    }

    public static int genAnswer(String[] args){
        if(args.length == 1) {
            answer = Integer.parseInt(args[0]);
        } else{
            answer = MIN + (int) (Math.random() * (MAX - MIN + 1));
        }
        return answer;
    }
    
    public static int readGuess(){
        System.out.print("Enter an integer between " + MIN + " and " + MAX + ":");
        guess = input.nextInt();
        return guess;
    }

    public static boolean checkGuess() {
        if(guess == answer) {
            System.out.println("Congretulation!");
            return true;
        }
        else if(guess > answer) {
            System.out.println("Try a lower number!");
            return false;
        }
        else{
            System.out.println("Try a higher number!");
            return false;
        }
    }

    public static void printResult(){
        while(count <= NUM_TRIES){
            if(guess == answer && count == 1) {
                System.out.println("You have tried " + count + " time");
                win = true;
                break;
            }
            else if(guess == answer){
                System.out.println("You have tried " + count + " times");
                win = true;
                break;
            }
            count++;
        }
        if(win == false){System.out.println("You have tried 5 times. You ran out of guesses");
            System.out.println("The answer is " + answer);
        }
    }

    public static void playGame(String[] args){
        System.out.println("Welcome to a number guessing game!");
        while(count <= NUM_TRIES){
            readGuess();
            if(checkGuess()){
                win = true;
                break;
            }
        count++;
        }
        printResult();
    }
}
 

