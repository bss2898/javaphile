import java.util.*;

public class db11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter integer in string form: ");
        String num = sc.next();
        int sumOdd = 0, sumEven = 0;
        for(int i = 0; i < num.length(); i++) {
            if(i % 2 == 0) sumEven += num.charAt(i) - '0';
            else sumOdd += num.charAt(i) - '0';
        }
        System.out.println((Math.abs(sumEven - sumOdd) % 11 == 0) ? "Divisible by 11" : "Not divisible by 11");
    }
}
