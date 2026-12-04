import java.util.*;

public class db6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter integer in string form: ");
        String num = sc.next();
        int sum = 0;
        for(char c : num.toCharArray()) sum += c - '0';
        char lastDigit = num.charAt(num.length() - 1);
        boolean divisibleBy2 = (lastDigit - '0') % 2 == 0;
        boolean divisibleBy3 = sum % 3 == 0;
        System.out.println((divisibleBy2 && divisibleBy3) ? "Divisible by 6" : "Not divisible by 6");
    }
}
