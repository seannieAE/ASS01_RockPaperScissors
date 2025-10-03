import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String playerA="";
        String playerB="";
        boolean done = false;

        do {
            System.out.println("Enter move for player A");
            playerA= in.nextLine();
            //check for three conditions R,P, or S
            if (playerA.equalsIgnoreCase("R") ||playerA.equalsIgnoreCase("S") ||playerA.equalsIgnoreCase("P")){
                done = true;
            }
        }while (!done);
        done=false;
        // validate input for player B
        do {
            System.out.println("Enter move for player B");
            playerB= in.nextLine();
            //check for three conditions
            if (playerB.equalsIgnoreCase("R") ||playerB.equalsIgnoreCase("S") ||playerB.equalsIgnoreCase("P")){
                done = true;
            }
        }while (!done);
        if (playerA.equalsIgnoreCase("R")){
            if (playerB.equalsIgnoreCase("R")){
                System.out.println("Its a tie");
                System.out.println("Play again Y/N");
            } else if (playerB.equalsIgnoreCase("S")){
                System.out.println("Rock breaks Scissors");
                System.out.println("Play again Y/N");
            }
            else {
                System.out.println("Paper covers Rock");
                System.out.println("Play again Y/N");
            }


        } else if (playerA.equalsIgnoreCase("S")) {
            if (playerB.equalsIgnoreCase("R")){
                System.out.println("Rock breaks Scissors");
                System.out.println("Play again Y/N");
            } else if (playerB.equalsIgnoreCase("S")) {
                System.out.println("Its a tie");
                System.out.println("Play again Y/N");
            }
            else {
                System.out.println("Scissors cuts Paper");
                System.out.println("Play again Y/N");
            }

        }
        else {
            if (playerB.equalsIgnoreCase("R")){
                System.out.println("Paper covers Rock");
                System.out.println("Play again Y/N");
            } else if (playerB.equalsIgnoreCase("S")) {
                System.out.println("Scissors cuts Paper");
                System.out.println("Play again Y/N");
            }
            else {
                System.out.println("Its a tie");
                System.out.println("Play again Y/N");
            }
        }

    }
}