import java.util.Scanner;
public class Wordle{
    /**
    * Method Name: playGame()
    * This method should allow the user to play a game of Wordle.
    * Precondition: The secret word and parameter word will be a 5-letter
    * word, all lowercase.
    * @param word the 5-letter word that the player must guess
    * @return true if the player guessed the word in 5 turns or less,
    * otherwise return false
    */
    public static boolean playGame(String word){
        Scanner sc = new Scanner(System.in);
        String guess = "";
        String currentAnswer = "";
        String currentGuess = "";
        int attemptNumber = 1;
        while (attemptNumber <= 5){
            System.out.print("Your Guess: ");
            guess = sc.nextLine(); 
            if (guess.length() > 5){
                System.out.println("Guess too long. Try again.");
                System.out.print("Your Guess: ");
                guess = sc.nextLine();
            }
            if (guess.equals(word)){
                return true;
            } else {
                for (int i = 0; i <= 5; i++){
                    if (i<5){
                        currentAnswer = word.substring(i, i+1);
                        currentGuess = guess.substring(i, i+1);
                    }else{
                        currentAnswer = word.substring(i);
                        currentGuess = guess.substring(i);
                    }
                
                    if (currentGuess.equals(currentAnswer)){
                        System.out.print(currentAnswer);
                    } else if(word.indexOf(currentGuess) != -1){
                        System.out.print("+");
                    } else {
                        System.out.print("*");
                    }
                }
                attemptNumber++;
                System.out.println("");
            }
        }
        return false;
    }
}    