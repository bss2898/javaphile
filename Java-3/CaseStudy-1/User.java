import java.util.HashMap;   
class User{
    static final int MAX_USERS=20;
    static HashMap<Integer,User> userList = new HashMap<>();//ArrayList of users is in Employee class but it is better to have it here as it is more relevant to user creation and validation. We can also use an array but HashMap provides better performance for search operations. and in manager creates users
    
    String username;
    String password;
    static User createUser(String username,String password){
        if(userList.size()>= MAX_USERS){
            System.out.println("User limit reached. Cannot create more users.");
            return null;
        }
        User user=new User();
        user.username=username;//See this later cause we are using both static and non-static variables with same name. It is not a good practice but we can use it for now.
        user.password=password;
        userList.put(userList.size()+101, user);
        return user;
    }
    static int getUserID(String username){
        for(int id:userList.keySet()){
            if(userList.get(id).username.equals(username)){
                return id;
            }
        }
        return -1; 
    }

}