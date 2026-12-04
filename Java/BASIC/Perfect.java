import java.util.*;
class Square{
	public static Boolean find(int a){
		int i=1;
		while(i*i<=a){
				if(i*i==a)
				return true;
				i++;
		}
		return false;
	}
}

class Perfect{
	public static void main(String [] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number to check");
		int a=sc.nextInt();

		Boolean res=Square.find(a);
		System.out.println("Perfect square:"+res);
	}
}