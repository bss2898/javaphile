import java.util.*;

class CountWBR{
	public static void main(String args[]){	
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter balls of color(w,b&r only)as a string ");
		String str=sc.next();
		char [] arr=str.toCharArray();
		sort(arr,arr.length); 
		
	}
	public static void sort(char a[],int n){
		int c1=0;
		int c2=0;
		int len=a.length-1;
		for(int i=0;i<len+1;i++){
			if(a[i]=='W')
				c1++;
			if(a[i]=='B')
				c2++;
		}
		for(int i=0;i<c1;i++)
			a[i]='W';
		for(int i=c1;i<c1+c2;i++)
			a[i]='B';
		for(int i=c2+c1;i<len+1;i++)
			a[i]='R';
		for(int i=0;i<n;i++)
			System.out.print(a[i]+" ");
	}
}