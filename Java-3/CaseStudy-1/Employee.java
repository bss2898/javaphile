
import java.util.ArrayList;

class Employee{
    String name;
    String username;
    String password;
    //for user creation this variables are needed. They are static as they are shared among all employees and users.
    static final int MAX_EMPLOYEES = 10;
    static final int MAX_USERS = 20;
    static Employee[] empList=new Employee[5];
    static int i=0;
    static ArrayList<User> userList=new ArrayList<>();
    static Employee createEmployee(String name,String username,String password){
        Employee emp=new Employee();
        emp.name=name;
        emp.username=username;
        emp.password=password;
        Employee.empList[Employee.i]=emp;
        Employee.i++;
        return emp;
    }

    static boolean checkEmp(String username,String password){
        for(int j=0;j<Employee.i;j++){
            if(Employee.empList[j].username.equals(username) && Employee.empList[j].password.equals(password)){
                return true;
            }
        }
        return false;
    }
    static int createUser(String username,String password){
        if(userList.size()<MAX_USERS){
            User user=User.createUser(username,password);
            if(user!=null){
                userList.add(user);
                return userList.size()+101; 
            }
            else {
                return -1;
            }
        }
        else {
            return -1;
        }
        

    }
    
    static boolean userValidate(String username,String password){
        System.out.println("Validating user credentials...");
        for(int j=101;j<=User.userList.size()+101;j++){
            if(User.userList.get(j).username.equals(username) && User.userList.get(j).password.equals(password)){
                return true;
            }
        }
        return false;
    }


    static void displayUserList(){
        System.out.println("List of users:");
        for(int j=101;j<User.userList.size()+100;j++){
            System.out.println("User ID: "+j+" Username: "+User.userList.get(j).username);
        }
    }
    static boolean userExists(String username){
        for(User user: userList){
            if(user.username.equals(username)){
                return true;
            }
        }
        return false;
        }
}
