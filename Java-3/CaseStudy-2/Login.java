import java.util.HashMap;

class Login{
    static HashMap<String,String> userList = new HashMap<>();
    boolean validateUser(String username, String password) {
        for(String username1: userList.keySet()){
            if(userList.get(username1).equals(password)){
                return true;
            }
        }
        return false; 
    }
    void Login(){
        
        
        for(int i=0;i<10;i++){
            userList.put("user"+i,"pass"+i);
        }
    }    
}
