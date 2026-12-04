import java.util.Scanner;

public class example {
       public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        //Menu show=new Menu();
        //show.display();
        LotManager man=LotManager.getManager();
            System.out.println(man.username1+"pass"+man.password);
            System.out.println("Enter login details:");
                System.out.println("Username:");
                String username=sc.next();
                System.out.println("Password:");
                String password=sc.next();
                if(man.manValidate(username,password)){
                    System.out.println("Valid credentials");
                }
                else {
                    System.out.println("Invalid credentials. Access denied.");
                }
    }
    
}
