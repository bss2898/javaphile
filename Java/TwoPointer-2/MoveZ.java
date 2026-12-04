import java.util.*;

class MoveZ{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++) a[i]=sc.nextInt();
        int i=0,j=0;
        while(j<n){
            if(a[j]!=0){
                int t=a[i];
                a[i]=a[j];
                a[j]=t;
                i++;
            }
            j++;
        }
        for(int k=0;k<n;k++) System.out.print(a[k]+" ");
    }
}
