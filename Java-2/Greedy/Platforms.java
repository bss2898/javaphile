import java.util.*;

class Platforms{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        int dep[]=new int[n];

        for(int i=0;i<n;i++)
            arr[i]=sc.nextInt();
        for(int i=0;i<n;i++)
            dep[i]=sc.nextInt();

        int res=find(n,arr,dep);
        System.out.println("Max platforms are:"+res);
    }

    static int find(int n,int arr[],int dep[]){
        int events[][]=new int[2*n][2];

        for(int i=0;i<n;i++){
            events[i][0]=arr[i];
            events[i][1]=1;
            events[i+n][0]=dep[i];
            events[i+n][1]=-1;
        }

        Arrays.sort(events,(a,b)->{
            if(a[0]==b[0]) return a[1]-b[1];
            return a[0]-b[0];
        });

        int c=0,res=0;
        for(int i=0;i<2*n;i++){
            c+=events[i][1];
            res=Math.max(res,c);
        }
        return res;
    }
}
