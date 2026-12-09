import java.util.Scanner;
public class DAY3test7 {
    public static void main(String[] args) {
        Scanner st=new Scanner(System.in);
        Scanner sc=new Scanner(System.in);
        System.out.print("enter your amount :");
        int amount=st.nextInt();
        System.out.print("enter the membership type :");
        String mem=sc.nextLine();
        if(amount>=5000)
          if(mem.equals("regular")){
           int s=10*amount/100;
           System.out.println("discount"+(amount-s));
           }
             else if(mem.equals("premium")){
              int m=20*amount/100;
              System.out.println("discount"+(amount-m));

    }
}
}