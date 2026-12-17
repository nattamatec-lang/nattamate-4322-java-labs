# Lab 4 – Methods and Arrays

- **Name:** Nattamate Chaibanjongwat
- **Student ID:** 693040432-2
- **Section:** 2

## Questions

1. In GuessingGamesWithHistory, why does sortAscending sort a copy of the array, and not the array that it receives? If it sorted the original array, what would the review of the guesses show?
ตอบ เพราะarrayที่ถูกเรียงใหม่จะถูกเรียงจากน้อยไปมากไม่ได้เรียงจากครั้งที่ทาย พอเรียกดูในreviewจะทำให้ลำดับเปลี่ยนเป็นน้อยไปมาก
2. In GuessingGamesWithHistory, why does hasGuessed need the parameter numGuesses? What could go wrong if it checked every element of the guesses array?
3. Why does SectionScores create its array with new int[numSections][], and not with new int[numSections][numStudents]?

## AI Usage Declaration (trial: does not change your score)

Answer honestly. Your answers do not change your score, and we will not use them to punish you. Code checks still happen as usual. Copy the block below four times: for Problem 2, Problem 3, Problem 4, and Problem 5.

### Problem ___

1. Did AI write or finish any of your code?
- [ ] Yes, more than half (> 50%)

If yes, write the name of the AI tool and the methods or lines that it wrote: 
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

2. Which part of your code are you least sure that you can explain?
    playGame
