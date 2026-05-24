//import java.util.Scanner;
//import java.util.Random;
//public class cwh_rockpaperscissor {
//    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        Random random=new Random();
//
//
//        // 0 = Rock, 1 = Paper, 2 = Scissors
//        String[] choices = {"Rock", "Paper", "Scissors"}; //String is used.
//
//        System.out.println("Welcome to Rock Paper Scissors!");
//        System.out.print("Enter your choice (Rock, Paper, or Scissors): ");
//        String userInput = sc.nextLine().trim().toLowerCase();
//
//        int userChoice ;
//        switch (userInput) {
//            case "rock":
//                userChoice = 0;
//                break;
//            case "paper":
//                userChoice = 1;
//                break;
//            case "scissors":
//                userChoice = 2;
//                break;
//            default:
//                System.out.println("Invalid input! Please enter Rock, Paper or Scissors.");
//                sc.close();
//                return;
//        }
//
//
//
//        int computerChoice = random.nextInt(3);  //computer ka kaam n-1
//
//        System.out.println("You chose: " + choices[userChoice]);
//        System.out.println("Computer chose: " + choices[computerChoice]);
//
//        // Determine winner
//
//        if (userChoice == computerChoice) {
//            System.out.println("It's a tie!");
//        } else if ((userChoice == 0 && computerChoice == 2) ||
//                (userChoice == 1 && computerChoice == 0) ||
//                (userChoice == 2 && computerChoice == 1)) {
//            System.out.println("You win!");
//        } else {
//            System.out.println("Computer wins!");
//        }
//
//        sc.close();
//    }
//}
