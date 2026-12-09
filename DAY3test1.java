import java.util.Scanner;
public class DAY3test1 {
    public static void main(String[] args) {
        Scanner st = new Scanner(System.in);
        System.out.println("enter the number");
        int num = st.nextInt();
        if (num <0){
            System.out.println("negative");
        }else{
            System.out.println("positive");
        }

    }
}
