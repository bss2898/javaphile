import java.util.*;

class EncodeOct{
	public static void main(String args[]){	
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		StringBuilder sb=new StringBuilder();
		char[] str=s.toCharArray();
		for(int i=0;i<str.length;i++){
			sb.append(str[i]);
			int c=1;
			int x=str[i];
			int f=0;
			if(i==str.length-1)f=1;
			while(f==0&&x==str[i+1]){
				c++;i++;
				if(i==str.length-1)f=1;
			}
			sb.append(Integer.toOctalString(c));
		}
		System.out.println(sb);
	}
}