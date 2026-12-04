import java.util.*;

public class db5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter integer in string form: ");
        String num = sc.next();
        char lastDigit = num.charAt(num.length() - 1);
        System.out.println((lastDigit == '0' || lastDigit == '5') ? "Divisible by 5" : "Not divisible by 5");
    }
}
