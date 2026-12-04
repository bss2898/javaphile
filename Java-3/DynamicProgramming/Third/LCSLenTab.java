import java.util.*;
class LCSValMemo{
	static String dp[][];
	
	static String lcs(String a,String b,int i,int j){
	if(i==0||j==0)return "";
	if(dp[i][j]!=null)return dp[i][j];
	if(a.charAt(i-1)==b.charAt(j-1))
	return dp[i][j]=lcs(a,b,i-1,j-1)+a.charAt(i-1);

	String x=lcs(a,b,i-1,j);
	String y=lcs(a,b,i,j-1);
	
	return dp[i][j]=x.length()>y.length()?x:y;
}
public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	String a=sc.next();
	String b=sc.next();
	dp=new String[a.length()+1][b.length()+1];
	System.out.println(lcs(a,b,a.length(),b.length()));
	}
}