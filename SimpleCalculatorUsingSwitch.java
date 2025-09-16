import java.util.Scanner;

public class SimpleCalculatorUsingSwitch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter an arithmetic expression: ");
        int number1 = input.nextInt();
        String operator = input.next();
        int number2 = input.nextInt();

        switch(operator){
            case "+": System.out.println("The sum is " + (number1 + number2));
            break;
            case "-": System.out.println("The subtraction is " + (number1 - number2));
            break;
            case "*": System.out.println("The multiplication is " + (number1 * number2));
            break;
            case "/": if(number2 == 0){
                System.out.println("Math Error: The divisor cannot be Zero");
            }
            else{
            System.out.println("The division is " + (number1 / number2));
            }
            break;
            default: System.out.println("Please use a valid operator");
            break;
        }
    }
}
