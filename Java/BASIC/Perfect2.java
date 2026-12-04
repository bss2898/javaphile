import java.util.*;
class Square{
	public static Boolean find(int a){
			long x=(long)Math.floor(Math.sqrt(a));
			long y=(long)Math.ceil(Math.sqrt(a));
			
			if(x==y)
			return true;
			else
			return false;
	}
}

class Perfect2{
	public static void main(String [] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number to check");
		int a=sc.nextInt();

		Boolean res=Square.find(a);
		System.out.println("Perfect square:"+res);
	}
}