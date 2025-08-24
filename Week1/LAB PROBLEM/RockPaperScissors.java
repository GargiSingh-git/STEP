/*
9. Rock-Paper-Scissors is a game played between a minimum of two players. Each player can
choose either rock, paper, or scissors. Here the game is played between a user and a
computer. Based on the rules, either a player or a computer will win. Show the stats of
player and computer win in a tabular format across multiple games. Also, show the winning
percentage between the player and the computer.
Hint =>
a. The rule is: rock-scissors: rock will win (rock crushes scissors); rock-paper: paper wins
(paper covers rock); scissors-paper: scissors win (scissors cuts paper)
b. Create a Method to find the Computer Choice using the Math.random
c. Create a Method to find the winner between the user and the computer
d. Create a Method to find the average and percentage of wins for the user and the
computer and return a String 2D array
e. Create a Method to display the results of every game and also display the average and
percentage wins
f. In the main take user input for the number of games and call methods to display results
*/
import java.util.Scanner;

public class RockPaperScissors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of games:");
        int games = sc.nextInt();
        sc.nextLine(); 

        String[][] results = new String[games][3]; 
        int playerWins = 0, computerWins = 0, draws = 0;

        for (int i = 0; i < games; i++) {
            System.out.println("Round " + (i + 1) + " - Enter Rock, Paper, or Scissors:");
            String playerChoice = sc.nextLine().trim();
            String computerChoice = getComputerChoice();
            String winner = findWinner(playerChoice, computerChoice);

            if (winner.equals("Player")) playerWins++;
            else if (winner.equals("Computer")) computerWins++;
            else draws++;

            results[i][0] = playerChoice;
            results[i][1] = computerChoice;
            results[i][2] = winner;
        }

        displayResults(results);
        String[][] stats = calculateStats(playerWins, computerWins, draws, games);
        display2DArray(stats);
    }

    public static String getComputerChoice() {
        int choice = (int) (Math.random() * 3);
        if (choice == 0) return "Rock";
        else if (choice == 1) return "Paper";
        else return "Scissors";
    }

    public static String findWinner(String player, String computer) {
        player = player.toLowerCase();
        computer = computer.toLowerCase();

        if (player.equals(computer)) return "Draw";

        if (player.equals("rock")) {
            if (computer.equals("scissors")) return "Player";
            else return "Computer";
        } else if (player.equals("paper")) {
            if (computer.equals("rock")) return "Player";
            else return "Computer";
        } else if (player.equals("scissors")) {
            if (computer.equals("paper")) return "Player";
            else return "Computer";
        }
        return "Invalid"; 
    }

    public static String[][] calculateStats(int playerWins, int computerWins, int draws, int games) {
        String[][] stats = new String[3][2];
        stats[0][0] = "Player Wins";
        stats[0][1] = String.valueOf(playerWins) + " (" + (playerWins * 100 / games) + "%)";
        stats[1][0] = "Computer Wins";
        stats[1][1] = String.valueOf(computerWins) + " (" + (computerWins * 100 / games) + "%)";
        stats[2][0] = "Draws";
        stats[2][1] = String.valueOf(draws) + " (" + (draws * 100 / games) + "%)";
        return stats;
    }

    public static void displayResults(String[][] results) {
        System.out.println("\nGame Results:");
        System.out.println("Round\tPlayer\tComputer\tWinner");
        for (int i = 0; i < results.length; i++) {
            System.out.println((i + 1) + "\t" + results[i][0] + "\t" + results[i][1] + "\t\t" + results[i][2]);
        }
    }

    public static void display2DArray(String[][] arr) {
        System.out.println("\nStatistics:");
        System.out.println("Category\tValue");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i][0] + "\t" + arr[i][1]);
        }
    }
}
