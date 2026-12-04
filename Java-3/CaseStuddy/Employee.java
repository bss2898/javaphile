import java.util.ArrayList;

class Employee{
    String name;
    String username;
    String password;

    static Employee[] empList=new Employee[5];
    static int i=0;

    static ArrayList<User> userList=new ArrayList<>();

    static Employee createEmployee(String name,String username,String password){
        Employee emp=new Employee();
        emp.name=name;
        emp.username=username;
        emp.password=password;
        empList[i]=emp;
        i++;
        return emp;
    }

    static boolean checkEmp(String username,String password){
        for(int j=0;j<i;j++){
            if(empList[j].username.equals(username) && empList[j].password.equals(password)){
                return true;
            }
        }
        return false;
    }

    static int createUser(String username,String password){
        if(userList.size()<20){
            User user=User.createUser(username,password);
            userList.add(user);
            return User.getUserID(username);
        }
        return -1;
    }

    static boolean userValidate(String username,String password){
        for(User u:userList){
            if(u.username.equals(username) && u.password.equals(password)){
                return true;
            }
        }
        return false;
    }

    static void displayUserList(){
        for(int id:User.userList.keySet()){
            System.out.println("ID:"+id+" Username:"+User.userList.get(id).username);
        }
    }

    static boolean userExists(String username){
        for(User u:userList){
            if(u.username.equals(username)){
                return true;
            }
        }
        return false;
    }
}