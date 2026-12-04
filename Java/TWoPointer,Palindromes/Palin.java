import java.util.*;

class Palin{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter string to check if palindrome:");
		String str=sc.nextLine();
		if(isPalin(str))
			System.out.println("Palindrome");
		else
		System.out.println("Not Palindrome");
	}
	public static boolean isPalin(String str){
		int i=0;
		int j=str.length()-1;
		while(i<j){
			if(str.charAt(i)!=str.charAt(j))
				return false;
			i++;
			j--;
		}
		return true;
	}
}