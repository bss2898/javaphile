import java.util.*;
class RobMemo{
	static int dp[];
	static int f(int a[],int i){
	if(i<0)return 0;
	if(dp[i]!=-1)return dp[i];
	return dp[i]=Math.max(f(a,i-1),a[i]+f(a,i-2));
	}
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	int n=sc.nextInt();
	int a[]=new int[n];
	for(int i=0;i<n;i++)a[i]=sc.nextInt();
	dp=new int[n];
	Arrays.fill(dp,-1);
	System.out.println(f(a,n-1));
  }
}