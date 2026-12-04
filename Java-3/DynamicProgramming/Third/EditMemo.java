import java.util.*;
class EditMemo{
	static int dp[][];
	static int ed(String a,String b,int i,int j){
	if(i==0)return j;
	if(j==0)return i;
	if(dp[i][j]!=-1)return dp[i][j];
	if(a.charAt(i-1)==b.charAt(j-1))
	return dp[i][j]=ed(a,b,i-1,j-1);
	return dp[i][j]=1+Math.min(ed(a,b,i-1,j),Math.min(ed(a,b,i,j-1),ed(a,b,i-1,j-1)));
}
public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	String a=sc.next();
	String b=sc.next();
	dp=new int[a.length()+1][b.length()+1];
	for(int i=0;i<=a.length();i++)
	Arrays.fill(dp[i],-1);
	System.out.println(ed(a,b,a.length(),b.length()));
	}
}