import java.util.*;
class Square{
	public static Boolean find(int a){
			int l=1,r=n;
			while(l<=r){
					if(m*m==n)
						return true;
					else if(m*m<n)
						l=m+1;
					else
						return false;
			}
	}
}

class Perfect4{
	public static void main(String [] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number to check");
		int a=sc.nextInt();

		Boolean res=Square.find(a);
		System.out.println("Perfect square:"+res);
	}
}