import java.util.Scanner;

public class Encode{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);	
		System.out.println("Enter string:");
		String str=sc.nextLine();
		StringBuilder sb=new StringBuilder();
		int flag=0;
		char[] arr=str.toCharArray();
		for(int i=0;i<arr.length;i++){
			int c=0;
			StringBuilder temp=new StringBuilder();
			temp.append('[');
			StringBuilder word=new StringBuilder();
			if(arr[i]!=' '){
			word.append(arr[i]);
			c++;
			}
			if(i==arr.length-1)flag=1;
			while(flag==0&&arr[i+1]!=' '){
				i++;
				if(arr[i]!=' ')
				word.append(arr[i]);
				c++;
				if(i==arr.length-1)flag=1;
			}
			word.reverse();
			temp.append(c);
			temp.append(']');
			temp.append(word);
			temp.append('[').append(c).append(']');
			
			c=0;
			sb.append(temp);
			if(i<arr.length-1)
			sb.append('_');
		}	
		System.out.println(sb);
	}

}