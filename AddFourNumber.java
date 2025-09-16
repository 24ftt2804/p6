import java.util.Scanner;

public class AddFourNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        double random1 = Math.random()*100;
        double random2 = Math.random()*100;
        double random3 = Math.random()*100;
        double random4 = Math.random()*100;
        int number1 = (int)random1;
        int number2 = (int)random2;
        int number3 = (int)random3;
        int number4 = (int)random4;

        int sum = number1 + number2 + number3 + number4;

        System.out.println("What is " + number1 + " + " + number2 + " + " + number3 + " + " + number4 + "?");
        int user = input.nextInt();

        if(user==sum){
            System.out.println("Well done, you are correct!");
        }
        else{
            System.out.println("Nice try, the sum should be " + sum);
        }
    }
}
