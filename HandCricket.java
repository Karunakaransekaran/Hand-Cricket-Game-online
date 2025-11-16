import java.util.Scanner;
import java.util.Random;

public class HandCricket {

    static final int OVERS = 20;
    static final int BALLS_PER_OVER = 6;
    static final int MAX_WICKETS = 10;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();

        System.out.println("=== HAND CRICKET: Team Virat vs Team Kohli ===");
        System.out.println("Rules summary:");
        System.out.println(" - Each team: 20 overs (120 balls), 10 wickets.");
        System.out.println(" - Batting number 1..6. Computer also chooses 1..6.");
        System.out.println(" - If numbers equal -> wicket. Otherwise batting side scores the batting number.");
        System.out.println(" - No extras. Invalid input counts as 0 (ball consumed).");
        System.out.println();

        // Let user choose which team they want to control
        String userTeam = chooseTeam(sc);

        System.out.println();
        System.out.println("Team Virat will bat first, Team Kohli will chase.");
        System.out.println();

        // Innings 1: Virat batting
        System.out.println("=== Innings 1: Team Virat batting ===");
        int scoreVirat = playInnings(sc, rnd, "Team Virat", userTeam.equals("Virat"), -1);

        // Innings 2: Kohli chasing
        System.out.println();
        System.out.println("=== Innings 2: Team Kohli chasing ===");
        int target = scoreVirat + 1;
        System.out.println("Target for Team Kohli: " + target);
        int scoreKohli = playInnings(sc, rnd, "Team Kohli", userTeam.equals("Kohli"), target);

        System.out.println();
        System.out.println("=== RESULT ===");
        System.out.println("Team Virat scored: " + scoreVirat);
        System.out.println("Team Kohli scored: " + scoreKohli);

        if (scoreKohli >= target) {
            System.out.println("Team Kohli wins!");
        } else {
            System.out.println("Team Virat wins!");
        }

        sc.close();
    }

    // Let user pick which team they control
    static String chooseTeam(Scanner sc) {
        while (true) {
            System.out.println("Which team do you want to control? Type 'Virat' or 'Kohli' (case insensitive).");
            System.out.print("Your choice: ");
            String choice = sc.nextLine().trim();
            if (choice.equalsIgnoreCase("Virat")) return "Virat";
            if (choice.equalsIgnoreCase("Kohli")) return "Kohli";
            System.out.println("Invalid choice. Please type exactly 'Virat' or 'Kohli'.");
        }
    }

    // Plays one innings. If isUserBatting true, human will enter batting numbers for that innings.
    // If target > 0 then chasing and we stop early if target reached.
    static int playInnings(Scanner sc, Random rnd, String teamName, boolean isUserBatting, int target) {
        int totalBalls = OVERS * BALLS_PER_OVER;
        int runs = 0;
        int wickets = 0;

        for (int ballIndex = 1; ballIndex <= totalBalls; ballIndex++) {
            int over = (ballIndex - 1) / BALLS_PER_OVER + 1;
            int ballInOver = (ballIndex - 1) % BALLS_PER_OVER + 1;
            System.out.println();
            System.out.println(teamName + " - Over " + over + " Ball " + ballInOver + " (Score " + runs + "/" + wickets + ")");

            int battingNumber;
            int bowlingNumber;

            if (isUserBatting) {
                battingNumber = getUserNumber(sc);
                bowlingNumber = rnd.nextInt(6) + 1;
                System.out.println("Computer bowled: " + bowlingNumber);
            } else {
                // Computer bats, user bowls
                battingNumber = rnd.nextInt(6) + 1;
                System.out.println("Computer played: " + battingNumber);
                System.out.println("Enter your bowl (1..6): ");
                bowlingNumber = getUserNumber(sc);
            }

            if (battingNumber == bowlingNumber) {
                wickets++;
                System.out.println("WICKET! " + teamName + " lost a wicket. Now: " + runs + "/" + wickets);
                if (wickets >= MAX_WICKETS) {
                    System.out.println(teamName + " all out.");
                    break;
                }
            } else {
                runs += battingNumber;
                System.out.println("Runs scored this ball: " + battingNumber + " -> Total " + runs + "/" + wickets);
            }

            // If chasing and target specified, stop if reached or exceeded
            if (target > 0 && runs >= target) {
                System.out.println(teamName + " has reached the target!");
                break;
            }
        }

        System.out.println(teamName + " innings finished with " + runs + "/" + wickets);
        return runs;
    }

    // Reads user number 1..6. If invalid, warns and returns 0 (counts as a ball consumed).
    static int getUserNumber(Scanner sc) {
        System.out.print("Enter a number (1..6): ");
        String line = sc.nextLine().trim();
        try {
            int val = Integer.parseInt(line);
            if (val >= 1 && val <= 6) {
                return val;
            } else {
                System.out.println("Invalid number entered (not 1..6). This ball counts as 0 runs.");
                return 0;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. This ball counts as 0 runs.");
            return 0;
        }
    }
}

