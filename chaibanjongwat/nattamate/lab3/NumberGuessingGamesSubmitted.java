package chaibanjongwat.nattamate.lab3;

import java.util.Scanner;

public class NumberGuessingGamesSubmitted {

    public static void main(String[] args) {

    int answer;
    int guess;
    int MIN;
    int MAX;
    int C;
    String a;

    Scanner input = new Scanner(System.in);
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
    C = input.nextInt();
    while(C <= 0){
        System.out.println("he maximum number of tries must be greater than 0");
        System.out.print("Enter the maximum number of tries:");
        C = input.nextInt();
    }
do{
    boolean win = false;
    if(args.length == 1) {
        answer = Integer.parseInt(args[0]);
    }
    else{answer = MIN + (int) (Math.random() * (MAX - MIN + 1));}

    System.out.println("Welcome to a number guessing game!");

    int count = 1;

    while(count <= C){
        System.out.print("Enter an integer between " + MIN + " and " + MAX + ":");
        guess = input.nextInt();
        if(guess == answer && count == 1) {
            System.out.println("Congretulation!");
            System.out.println("You have tried " + count + " time");
            win = true;
            break;
        }else if(guess == answer) {
            System.out.println("Congretulation!");
            System.out.println("You have tried " + count + " times");
            win = true;
            break;
        }else if(guess != answer) {
            if(guess > answer) {
                System.out.println("Try a lower number!");
            }else {
                System.out.println("Try a higher number!");
            }
        }
        count++;
    }
    if(win == false){System.out.println("You have tried " + C + " times. You ran out of guesses");
                    System.out.println("The answer is " + answer);}

    System.out.print("Want to play again (Y or y):");
    String A = input.next();
    a = A.toLowerCase();
}while(a.equals("y"));
    System.out.println("Thank you for playing our games. Bye!");
}
}

