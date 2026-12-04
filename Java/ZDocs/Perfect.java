import java.util.Scanner;

public class Perfect{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter boundaries");
		int l=sc.nextInt();
		int u=sc.nextInt();
		int sum=0;
		for(int i=l;i<=u;i++){
			boolean ch=isPer(i);
			if(ch)
				sum=sum+i;
		}
		System.out.println("Sum:"+sum);
	}
	static boolean isPer(int n){
		int x=(int)(Math.sqrt(n));
		if(x*x==n)
			return true;
		return false;
		
	}
}