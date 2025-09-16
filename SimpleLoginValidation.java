import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class SimpleLoginValidation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        String username = "Ahmad Ali";
        String password = "12345";
        LocalDateTime ldt = LocalDateTime.now();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HH:mm:ss");     
        String formattedLDT = ldt.format(dtf);

        System.out.println("Please enter your username: ");
        String user = input.nextLine();
        System.out.println("Please enter the password: ");
        String pass = input.nextLine();

        if(user.equals(username)==false){
            System.out.println("\nError: Invalid Username.");
        }
        else{
            if(pass.equals(password)==false){
                System.out.println("\nError: Password does not match.");
            }
            else{
                System.out.println("\nWelcome " + username + ". The time now is " + formattedLDT);
            }
        }

    }
}
