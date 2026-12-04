import java.util.*;
class LCSLenMemo{
static int dp[][];

static int lcs(String a,String b,int i,int j){
	if(i==0||j==0)return 0;
	if(dp[i][j]!=-1)return dp[i][j];
	if(a.charAt(i-1)==b.charAt(j-1))
	return dp[i][j]=1+lcs(a,b,i-1,j-1);
	return dp[i][j]=Math.max(lcs(a,b,i-1,j),lcs(a,b,i,j-1));
}
public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	String a=sc.next();
	String b=sc.next();
	dp=new int[a.length()+1][b.length()+1];
	for(int i=0;i<=a.length();i++)
	Arrays.fill(dp[i],-1);
	System.out.println(lcs(a,b,a.length(),b.length()));
	}
}