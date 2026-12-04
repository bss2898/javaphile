import java.util.Scanner;

class SlidWin2{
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
        double s=0;
        double res[]=new double[n-k+1];
        for(int i=0;i<k;i++)
            s+=a[i];
        res[0]=s/k;
        for(int i=1;i<=n-k;i++){
            s+=a[i+k-1];
            s-=a[i-1];
            res[i]=s/k;
        }
        for(double x:res)
            System.out.print(x+" ");
    }
} 
 