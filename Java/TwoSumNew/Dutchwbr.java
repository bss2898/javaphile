import java.util.*;

class Dutchwbr{
	public static void main(String args[]){	
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter balls of color(w,b&r only)as a string ");
		String str=sc.next();
		char [] arr=str.toCharArray();
		sort(arr,arr.length); 
		
	}
	public static void sort(char a[],int n){
		int m=0;
		int l=0;
		int h=n-1;
		while(m<=h){
			if(a[m]=='W'){
			    char t=a[m];
				a[m]=a[l];
				a[l]=t;
				l++;m++;
			}
			else if(a[m]=='B')
				m++;
			else{
				char t=a[h];
				a[h]=a[m];
				a[m]=t;
				h--;
			}
		}
		
		
		for(int i=0;i<n;i++)
			System.out.print(a[i]+" ");
	}
}