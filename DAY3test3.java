import java.util.Scanner;
public class DAY3test3 {
    public static void main(String[]args){
        Scanner st = new Scanner(System.in);
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number a");
        System.out.println("enter the number b");
        int a = st.nextInt();
        int b = sc.nextInt();
        if(a>b){
            System.out.println(a+" is greater than "+b);
        }else{
            System.out.println(b+" is greater than "+a);
        }

    }
}
