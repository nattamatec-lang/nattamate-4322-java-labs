package chaibanjongwat.nattamate.lab4;

import java.util.Scanner;

public class GuessingGamesWithMethods {

    static int MIN;
    static int MAX;
    static int NUM_TRIES;
    static int count = 1;
    static boolean win = false;
    static int answer;
    static int guess;
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        configure();
        playGames(args);
    }

    public static void configure(){
        System.out.print("Enter the min value:");
        MIN = input.nextInt();
        System.out.print("Enter the max value:");
        MAX = input.nextInt();
        while(MAX < MIN){
            System.out.println("The max value must be at least equal to the min value");
            System.out.print("Enter the max value:");
            MAX = input.nextInt();
        }
        System.out.print("Enter the maximum number of tries:");
        NUM_TRIES = input.nextInt();
        while(NUM_TRIES <= 0){
            System.out.println("The maximum number of tries must be greater than 0 and ask for it again.");
            System.out.print("Enter the maximum number of tries:");
            NUM_TRIES = input.nextInt();
        }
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

    public static boolean playAgain(String[] args){
        System.out.print("Want to play again (Y or y):");
        String again = input.next();
        String Again = again.toLowerCase();
        if(Again.equals("y")){
        return true;
        }
        return false;
    }

    public static void playGames(String[] args){
        System.out.println("Welcome to a number guessing game!");
        do{
            genAnswer(args);
            count = 1;
            win = false;
            while(count <= NUM_TRIES){
                readGuess();
                if(checkGuess()){
                    win = true;
                    break;
                }
            count++;
            }
            printResult();
        }while(playAgain(args));
        System.out.println("Thank you for playing our games. Bye!");
    }
}

