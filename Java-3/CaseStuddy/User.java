import java.util.HashMap;

class User{
    static HashMap<Integer,User> userList=new HashMap<>();

    String username;
    String password;

    static User createUser(String username,String password){
        User u=new User();
        u.username=username;
        u.password=password;
        userList.put(userList.size()+101,u);
        return u;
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