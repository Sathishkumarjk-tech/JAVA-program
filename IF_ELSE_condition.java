import java.util.Scanner;
public class IF_ELSE_condition {
    public static void main(String[] args){
        Scanner st =new Scanner(System.in);
        System.out.print("enter your age");
        int age = st.nextInt();
        if(age>=18){
            System.out.println("your eligeble for voting");

        }
        else{
            System.out.println("your not eligible for voting");

        }
        st.close();
    }
}
