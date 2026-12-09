import java.util.Scanner;

public class nested_if {
    public static void main(String[] args){
        Scanner st =new Scanner(System.in);
        System.out.print("enter your mark");
        double mark = st.nextDouble();
        if(mark>=35){
            System.out.println("pass");
              }if(mark>=85){
                System.out.println("distinction");
              }else if(mark<35){
                    System.out.println("fail");
                }
              }

        }
        
    