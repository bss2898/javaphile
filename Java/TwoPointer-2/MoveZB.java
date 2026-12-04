import java.util.*;

class MoveZB{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++) 
			a[i]=sc.nextInt();
        int i=n-1,j=n-1;
        while(j>=0){
            if(a[j]!=0){
                int t=a[i];
                a[i]=a[j];
                a[j]=t;
                i--;
            }
            j--;
        }
        for(int k=0;k<n;k++) 
			System.out.print(a[k]+" ");
    }
}
