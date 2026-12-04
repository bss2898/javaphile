import java.util.*;

class Quick2{
    static void quickSort(int[] arr,int low,int high){
        if(low<high){
            int p=partition(arr,low,high);
            quickSort(arr,low,p);
            quickSort(arr,p+1,high);
        }
    }
    static int partition(int[] arr,int low,int high){
        int pivot=arr[low];
        int i=low-1;
        int j=high+1;
        while(true){
            do{
                i++;
            }while(arr[i]<pivot);
            do{
                j--;
            }while(arr[j]>pivot);
            if(i>=j)
                return j;
            int t=arr[i];
            arr[i]=arr[j];
            arr[j]=t;
        }
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++)
            arr[i]=sc.nextInt();
        quickSort(arr,0,n-1);
        for(int i=0;i<n;i++)
            System.out.print(arr[i]+" ");
    }
}
