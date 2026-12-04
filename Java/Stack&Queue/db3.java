import java.util.*;

public class db3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter integer in string form: ");
        String num = sc.next();
        int sum = 0;
        for(char c : num.toCharArray()) {
            sum += c - '0';
        }
        System.out.println(sum % 3 == 0 ? "Divisible by 3" : "Not divisible by 3");
    }
}
