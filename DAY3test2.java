import java.util.Scanner;
public class DAY3test2 {
    public static void main(String[] args){
        Scanner st = new Scanner(System.in);
        System.out.println("enter the number");
        int num = st.nextInt();
        if(num % 2==0){
            System.out.println("even");
        }else{
            System.out.println("odd");
        }
    }
}
