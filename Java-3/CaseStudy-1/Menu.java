import java.util.Scanner;
class Menu {
       void display(){
            Scanner sc=new Scanner(System.in);
            LotManager man=LotManager.getManager();
            LotManager.EmpCreation Emp=man.new EmpCreation();
           //HashMap<User,Integer> userIds=new HashMap<>();//to store user and their ids it already exists in User class
            System.out.println(man.username1);
             while(true){
            System.out.println("1.Manager\t2.Employee\n3.User");
            int ch=sc.nextInt();
            if(ch==2){
                //If no employees have been created
                    if(man.NoEmployees()){
                        System.out.println("No employees found. Please contact the manager.");
                        continue;
                    }
                    //Validate employee credentials but creation pending
                    System.out.println("Enter login details:");
                    System.out.println("Username:");
                    String username=sc.next();
                    System.out.println("Password:");
                    String password=sc.next();
                    boolean isEmployee=Employee.checkEmp(username,password);
                    if(!isEmployee){
                        System.out.println("Invalid credentials. Access denied.");
                        continue;
                    }
                while(true){
                    //Can write in single sout statement but for better readability in single lines 
                    System.out.println("Enter Options:");
                    System.out.println("1.Check Availability");
                    System.out.println("2.Issue Ticket");
                    System.out.println("3.User List");
                    System.out.println("4.Logout");
                    System.out.println("*.Evacuate");
                    int empCh=sc.nextInt();
                    switch(empCh){
                        case 1:
                            //Check availability pending
                            break;
                        case 2:
                            //Issue ticket pending
                            break;
                        case 3:
                            Employee.displayUserList();
                            break;
                        case 4:break;
                        case 5:
                            System.out.println("Evacuating parking lot...");
                            break;
                        default:
                            System.out.println("Option not available. Please select a valid option.");
                            break;
                    }
                    if(empCh==4 || empCh==5) break;
                }
            }//for employee
            //For manager and user login 
            if(ch==1){
                System.out.println("MANAGER\nEnter login details:");
                System.out.println("Username:");
                String username=sc.next();
                System.out.println("Password:");
                String password=sc.next();
                //Validate manager credentials but creation pending
                boolean isValid=LotManager.manValidate(username,password);
                if(isValid){//working until validation
                    while(true){
                        System.out.println("1.Add employee");
                        System.out.println("2.Remove employee");
                        System.out.println("3.View employee details");
                        System.out.println("4.Logout");
                        int opt=sc.nextInt();
                        switch(opt)
                        {
                            case 1:
                                LotManager.EmpCreation.createEmp();//or man.createEmp() as it is static
                                break;
                            case 2:
                                //Remove employee pending
                                break;
                            case 3:
                                //View employee details pending
                                break;
                            case 4:
                                break;
                            default:
                                System.out.println("Option not available. Please select a valid option.");
                                break;
                      }
                        if(opt==4) break;
                    }
                }
                else {
                    System.out.println("Invalid credentials. Access denied.");
                }
            }//for manager


            if(ch==3){//For user
                if(LotManager.getManager()==null||man.NoEmployees()){
                    System.out.println("No manager or employees found. Please contact the manager.");
                    continue;

                }
                System.out.println("1.Login as user");
                System.out.println("2.Create new user");
                int userCh=sc.nextInt();
                if(userCh==1){
                    //System.out.println("Enter user Id:");
                    //int userId=sc.nextInt();
                    //Should not ask userID here cause it is for uniqueness and used for parklot assignment processes
                    
                    System.out.println("Enter login details:\nUsername:");
                    String username=sc.next();
                    System.out.println("Password:");
                    String password=sc.next();
                    boolean validUser=Employee.userValidate(username,password);
                if(!validUser){
                    System.out.println("Invalid user credentials. Access denied.");
                    continue;
                }
                else {
                    System.out.println("User login successful.\n The user ID:"+User.getUserID(username));
                }
                
            }
            else if(userCh==2){
                System.out.println("Enter details for user creation:\nEnter username:");
                String username=sc.next();
                System.out.println("Enter password:");
                String password=sc.next();
                //Generate a user ID to store and show it to user for future login.if user can't think of it ask them to enter username to get userID and then user ID and password to login as 
                //user ID will be helpful when used in parking cause it will be unique!
                //Validate user credentials
                boolean isNewuser=Employee.userExists(username);
                    if(!isNewuser){
                        int CreatedId=Employee.createUser(username,password);
                    if(CreatedId==-1){
                        System.out.println("Users limit reached. Cannot create more users.");
                        continue;
                    }
                    else {
                        System.out.println("User created successfully with userID:"+CreatedId);
                    }
                    }
                    else {
                        System.out.println("Duplicate user found.\nChoose another username .");
                        continue;
                    }
                 }
                 else{
                    System.out.println("Option not available. Please select a valid option.");
                }
                while(true){
                    System.out.println("1.Check availability & Book parking spot");
                    System.out.println("3.Logout");
                    int chpark=sc.nextInt();
                    switch(chpark){
                        case 1:
                            //UserParking.checkAvailabilty();
                            break;
                        case 2:
                            //Book parking spot pending
                            break;
                        case 3:
                            break;
                        default:
                            System.out.println("Option not available. Please select a valid option.");
                            break;
                    }
                    if(chpark==3) break;
                 }//parking previleges for user
               
                
                
            }
            //for user
        }//Whole menu
    }
}
