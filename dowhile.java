import java.util.Scanner;
public class dowhile {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int choice;
            do {
                System.out.println("__menu__");
                System.out.println("porfile");
                System.out.println("settings");
                System.out.println("home");
                System.out.println("exit");
                
                choice = sc.nextInt();
                
            } while (choice !=0);
            System.out.println("Progeam exited");
        }

    
    }
}
