import java.util.*;
class MCPMemo{
static int dp[][];
	static int f(int a[][],int i,int j){
		if(i<0||j<0)return Integer.MAX_VALUE;
		if(i==0&&j==0)return a[0][0];
		if(dp[i][j]!=-1)return dp[i][j];
		return dp[i][j]=a[i][j]+Math.min(f(a,i-1,j),Math.min(f(a,i,j-1),f(a,i-1,j-1)));
		}
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	int n=sc.nextInt();
	int m=sc.nextInt();
	int a[][]=new int[n][m];
	for(int i=0;i<n;i++)
	for(int j=0;j<m;j++)
	a[i][j]=sc.nextInt();
	dp=new int[n][m];
	for(int i=0;i<n;i++)
	Arrays.fill(dp[i],-1);
	System.out.println(f(a,n-1,m-1));
	}
}