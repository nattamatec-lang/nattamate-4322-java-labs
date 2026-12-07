package chaibanjongwat.nattamate.lab3;

import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

    int answer;
    int guess;
    int MAX = 20;
    int MIN = 1;
    int count = 1;
        if(args.length == 1) {
            answer = Integer.parseInt(args[0]);
        }
        else{answer = MIN + (int) (Math.random() * (MAX - MIN + 1));}
        System.out.println("Welcome to a number guessing game!");

    while(count <= 5){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer between 1 and 20:");
        guess = input.nextInt();
        if(guess == answer && count == 1) {
            System.out.println("Congretulation!");
            System.out.println("You have tried " + count + " time");
            return;
        }else if(guess == answer) {
            System.out.println("Congretulation!");
            System.out.println("You have tried " + count + " times");
            return;
        }else if(guess != answer) {
            if(guess > answer) {
                System.out.println("Try a lower number!");
            }else {
                System.out.println("Try a higher number!");
            }
        }
    count++;
    }
    System.out.println("You have tried 5 times. You ran out of guesses");
    System.out.println("The answer is " + answer);
    }
}
