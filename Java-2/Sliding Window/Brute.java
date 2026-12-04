import java.util.Scanner;

class Brute{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        if(k>n)return;
        int a[]=new int[n];
        for(int i=0;i<n;i++)
            a[i]=sc.nextInt();
        solve(a,n,k);
    }
    public static void solve(int a[],int n,int k){
        double res[]=new double[n-k+1];
        for(int i=0;i<=n-k;i++){
            double s=0;
            for(int j=i;j<i+k;j++)
                s+=a[j];
            res[i]=s/k;
        }
        for(double x:res)
            System.out.print(x+" ");
    }
}
