import java.util.Scanner;
public class scanner {
    public static void main(String[]args){
    Scanner st =new Scanner(System.in);
    System.out.println("enter your name");
    String name =st.nextLine();
    System.out.println("enter your age");
    int age = st.nextInt();
    System.out.println("enter your mark");
    double mark = st.nextDouble();
    System.out.println(name);
    System.out.println(age);
    System.out.println(mark);
    }
}
