import java.util.*;

class TwoSumHSi{
    public static void main(String args[]){    
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size of array:");
        int n=sc.nextInt();
        int[][] arr=new int[n][2];
        System.out.println("Enter array of size "+n);
        for(int i=0;i<n;i++){
            arr[i][0]=sc.nextInt();
            arr[i][1]=i; 
        }
        HashC(arr,n);
    }
    
    public static void HashC(int[][] arr,int n){
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int i=0;i<n;i++){
            int val=arr[i][0];
            if(hm.containsKey(-val)){
                System.out.println(hm.get(-val)+" "+arr[i][1]);
                return;
            }else{
                hm.put(val,arr[i][1]);
            }
        }
        System.out.println("-1 -1");
    }
}
