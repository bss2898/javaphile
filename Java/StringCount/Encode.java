import java.util.*;
//Refer EncodeO








class Encode{
	public static void main(String args[]){	
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		StringBuilder sb=new StringBuilder();
		char[] str=s.toCharArray();
		for(int i=0;i<str.length-1;i++){
			sb.append(str[i]);
			int c=1;
			int x=str[i];
			while(i<str.length&&x==str[i+1]){
				c++;i++;
			}
			sb.append(c);
		}
		System.out.println(sb);
	}
}