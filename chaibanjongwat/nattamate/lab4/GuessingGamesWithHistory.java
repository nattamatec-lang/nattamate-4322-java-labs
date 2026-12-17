package chaibanjongwat.nattamate.lab4;

import java.util.Arrays;
import java.util.Scanner;

public class GuessingGamesWithHistory {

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
        int[] history = new int[NUM_TRIES];

        System.out.println("Welcome to a number guessing game!");

        do{
            genAnswer(args);
            boolean win = false;
            int tries = 0;

            while(!win && tries < NUM_TRIES){
            guess = readGuess();
            if(hasGuessed(history,tries,guess)){
                System.out.print("You already guessed " + guess + ". Try another number.");
            }else{
                history[tries] = guess;
                tries++;
                win = checkGuess();
            }
        }
        printResult();
        displayGuesses(history);
        }while(playAgain(args));
        System.out.println("Thank you for playing our games. Bye!");
    }

    public static boolean hasGuessed(int[] guesses, int numGuesses, int guess){
        for(int i = 0;i < NUM_TRIES;i++){
            if(guesses[i] == guess){
                return true;
            }
        }
        return false;
    }

    public static int[] sortAscending(int[] values){
        int[] copy = Arrays.copyOf(values,values.length);
            int lastIndex = values.length - 1;
            for(int lastPlace = lastIndex; lastPlace >= 1; lastPlace--){
                int maxLoc = 0;
                for(int j = 1; j <= lastPlace; j++){
                    if(copy[j] > copy[maxLoc])
                    maxLoc = j;
                }
        int tmp = copy[lastPlace];
        copy[lastPlace] = copy[maxLoc];
        copy[maxLoc] = tmp;
        }
        return copy;
    }

    public static void displayGuesses(int[] guesses){
        System.out.print("Your guesses from lowest to highest:[");
        for(int i=0;i<guesses.length;i++){
            System.out.print(guesses[i] + " ");
        }
        System.out.print("]");
    }

    public static void lookUpGuess(int[] guesses){
        int see;
        System.out.print("Enter a guess number to see it (1-" + NUM_TRIES +"):");
        see = input.nextInt();
        System.out.println("guess "+ see + ": " + guesses[see]);
    }

    public static void reviewGuesses(int[] guesses){
        System.out.print("Review your guesses (a = all, g = one guess, other key = done):");
        String review = input.next();
        if (review.equals("a")) {
            displayGuesses(guesses);
        } else if (review.equals("g")) {
            lookUpGuess(guesses);
        } else {
            return;
        }
    }
}