import java.util.*;

class EncodeInc {
    public static void main(String args[]) {    
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        char[] arr = s.toCharArray();
        
        for (int i = 0; i < arr.length; i++) {
            char x=arr[i];
            int shift=i;
            if (Character.isLowerCase(x)){
                arr[i]=(char)('a'+(x-'a'+shift)%26);
            } 
            else if (Character.isUpperCase(x)) {
                arr[i]=(char)('A'+(x-'A'+shift)%26);
            }
        }
        
        for (char c:arr)
            System.out.print(c+	"  ");
    }
}
