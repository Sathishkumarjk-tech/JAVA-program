import java.util.Scanner;
public class DAY3test4 {
    public static void main(String[] args){
        Scanner st = new Scanner(System.in);
        System.out.print("enter your citizenship:");
        String c= st.nextLine();
        System.out.print("enter your age:");
        int a= st.nextInt();
        if(c.equals("indian")){
            if(a>=18){
                System.out.println("you can vote");
            }
            else{
                System.out.println("your cannot vote");

            }
        }
        
        else{
            System.out.println("your cannot vote");
        }
    }
}

    
