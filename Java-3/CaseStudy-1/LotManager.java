import java.util.Scanner;
public class LotManager{
    static Scanner sc=new Scanner(System.in);
    static LotManager man1=new LotManager(); 
    String username1;
    String password;
    
    private LotManager(){
        username1="bss3012";
        password="TheOne";
    };
    static boolean createManager(){
           return man1!=null;
    }
    static boolean manValidate(String username,String password){
        //Validation pending
        if(username.equals("bss3012") && password.equals("TheOne")){
            return true;
        }
        return false;
    }
    static LotManager getManager(){
        return man1;
    }
    static int empCount=0;
     boolean NoEmployees(){
            return empCount==0;
        }

    //From here onwards, the code is for employee creation and validation. It is an inner class of LotManager as it is closely related to the manager and can access its members if needed.
    class EmpCreation {
        boolean userExists(String username,String password){
            //Validation pending
            return Employee.checkEmp(username, password);
        }
        
        static Employee createEmp(){
            if(empCount<5){
                System.out.println("Enter Full name:");
                String name=sc.nextLine();
                name=name.trim();
                System.out.println("Enter username:");
                String username=sc.nextLine();
                username=username.trim();
                System.out.println("Enter password:");
                String password=sc.nextLine();
                password=password.trim();
                Employee empCreated=Employee.createEmployee( name,username, password);  
                empCount++;
                return empCreated;
            }
            else {
                System.out.println("Employee limit reached. Cannot create more employees.");
                return null;
            }
        }
    }

}




