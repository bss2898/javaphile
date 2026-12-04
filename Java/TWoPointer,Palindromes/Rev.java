import java.util.*;

class Rev{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter string to reverse:");
		String str=sc.nextLine();
		
		int i=0,j=str.length()-1;
		char[] arr=str.toCharArray();
		StringBuilder sb=new StringBuilder();
		while(i<j){
			char t=arr[i];
			arr[i]=arr[j];
			arr[j]=t;
			i++;j--;
		}
		for(char x:arr)
			sb.append(x);
		System.out.println("Reversed string:"+sb);
	}
}