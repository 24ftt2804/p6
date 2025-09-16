import java.util.Scanner;

public class RockPaperScissor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Random number limit to 0, 1 & 2
        // int limit = 3;
        // int computerRPS = (int)(Math.random()*limit);
        
        // I just realised they asked to use modulus...
        int computerRPS = (int)(Math.random()*100 % 3);

        System.out.println("Enter rock (0), paper (1), scissor(2)");
        int userRPS = input.nextInt();

        if(computerRPS==0 && userRPS==0){
            System.out.println("The computer is rock. You are rock. It is a draw.");
        }
        else if(computerRPS==1 && userRPS==1){
            System.out.println("The computer is paper. You are paper. It is a draw.");
        }
        else if(computerRPS==2 && userRPS==2){
            System.out.println("The computer is scissor. You are scissor. It is a draw.");
        }
        else if(computerRPS==0 && userRPS==1){
            System.out.println("The computer is rock. You are paper. You Win.");
        }
        else if(computerRPS==0 && userRPS==2){
            System.out.println("The computer is rock. You are scissor. You Lose.");
        }
        else if(computerRPS==1 && userRPS==0){
            System.out.println("The computer is paper. You are rock. You Lose.");
        }
        else if(computerRPS==1 && userRPS==2){
            System.out.println("The computer is paper. You are scissor. You Win.");
        }
        else if(computerRPS==2 && userRPS==0){
            System.out.println("The computer is scissor. You are rock. You Win.");
        }
        else if(computerRPS==2 && userRPS==1){
            System.out.println("The computer is scissor. You are paper. You Lose.");
        }
    }
}
