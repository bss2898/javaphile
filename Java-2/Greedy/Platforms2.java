import java.util.*;

class Trains{
    int atime,ftime;
    Trains(int atime,int ftime){
        this.atime=atime;
        this.ftime=ftime;
    }
}

class Platforms2{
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
        Trains tr[]=new Trains[n];
        for(int i=0;i<n;i++){
            tr[i]=new Trains(arr[i],dep[i]);
        }

        int events[][]=new int[2*n][2];
        int k=0;
        for(int i=0;i<n;i++){
            events[k][0]=tr[i].atime;
            events[k][1]=1;      
            k++;
            events[k][0]=tr[i].ftime;
            events[k][1]=-1;     
            k++;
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
