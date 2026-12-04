import java.util.*;

class RemCons{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String(Uppercase letters)");
		String s=sc.next();
		char[] arr=s.toCharArray();
		System.out.println(tp(arr,arr.length));
	}
	
	public static String tp(char a[],int n){
		if(n==0)return "";
		int i=0;
		for(int j=1;j<n;j++){
			if(a[j]!=a[i]){
				i++;
				a[i]=a[j];
			}
		}
		return new String(a,0,i+1);
	}
}
