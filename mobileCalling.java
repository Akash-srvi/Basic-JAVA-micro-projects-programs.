import java.util.*;

class Operations{
    void calling(int number){
        System.out.println("Incoming calling.....");
    }
    void messages(String s1){
        System.out.println("You got text :"+s1);
    }
}
public class mobileCalling {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        Operations op  = new Operations();
        System.out.println("Enter the code:");
       String  a = sc.nextLine();
        try{
            int input=Integer.parseInt(a);
            op.calling(input);
        }
        catch(NumberFormatException e){
            op.messages(a);
        }
       sc.close();
    }
}
