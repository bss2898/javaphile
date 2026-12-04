import java.util.Scanner;
class Close{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int c=0;
		while(a>0){
			a=a&(a-1);
			c++;
		}
		System.out.println(c);
	}
}