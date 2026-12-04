import java.util.*;
class SubserSum{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int tar=sc.nextInt();
        //boolean found=find(arr,0,n,tar);
        boolean found=isSubSet(arr,n,tar);
        if(found){
            System.out.println("Yes");
        }
        else{
            System.out.println("No");
        }
    }
    static boolean find(int arr[],int i,int n,int tar){
        if(tar==0)
            return true;
        if(n==0)
            return false;
        if(arr[i]>tar)
            return find(arr,i+1,n-1,tar);
        return find(arr,i+1,n-1,tar-arr[i])||find(arr,i+1,n-1,tar);
    }
    static boolean isPart(int arr[],int n){
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=arr[i];
        }
        if(sum%2==1)
            return false;
        return find(arr,0,n,sum/2);
    }
    static boolean isSubSet(int arr[],int n,int sum){
        boolean dp[][]=new boolean[n+1][sum+1];
        for(int i=0;i<=n;i++){
            dp[i][0]=true;
        }
        for(int j=1;j<=sum;j++){
            dp[0][j]=false;
        }
        for(int i=1;i<n;i++){
            for(int j=1;j<=sum;j++){
                if(j<arr[i-1])
                    dp[i][j]=dp[i-1][j];
                else
                    dp[i][j]=(dp[i-1][j])||(dp[i-1][j-arr[i-1]]);
            }
        }
        return dp[n][sum];
    }
}