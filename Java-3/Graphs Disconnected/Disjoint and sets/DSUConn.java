import java.util.*;

public class DSUConn{
    int par[];
    int size[];
    int n;
    public DSUConn(int n){
        this.n=n;
        par=new int[n];
        for(int i=0;i<n;i++){
            par[i]=i;
        }
        size=new int[n];
        for(int i=0;i<n;i++)
            size[i]=1;

    }
    void union(int i,int j){
        int i1=find(i);
        int i2=find(j);
        if(i1==i2)
            return;
        par[i1]=i2;
        size[i2]=size[i1]+size[i2];
    }

    int getSize(int x){
        if(x==par[x])
            return size[x];
        return getSize(par[x]);
    }
    
    // int union2(int i1,int i2){
    //     if(i1==i2)
    //         return i1;
    //     return union2(i2,par[i2]);
    // }
    int find(int i){
        if(par[i]==i)
            return i;
        return find(par[i]);
    }

    // void query(){
    //     System.out.println("Enter two relations:");
    //     Scanner sc=new Scanner(System.in);
    //     int i1=find(sc.nextInt());
    //     int i2=find(sc.nextInt());
    //     if(i1!=i2)
    //         System.out.println("Not friends");
    //     else
    //         System.out.println("They are friends");

    // }
    // void count(){
    //     boolean vis[]=new boolean[n];
    //     int ans=0;
    //     for(int i=0;i<n;i++){
    //         if(!vis[i]){
    //             dfs(i,vis);
    //             ans++;
    //         }
    //     }
    //     System.out.println("No. of groups="+ans);
    // }
    // void dfs(int i,boolean vis[]){
    //     int i1=par[i];
    //     vis[i]=true;
    //     if(!vis[i1])
    //         dfs(i1,vis);
    // }
    // void dfs1(int i,boolean vis[],ArrayList<Integer> al){
    //     int i1=par[i];
    //         vis[i]=true;
    //         al.add(i);
    //         if(!vis[i1])
    //         dfs1(i1,vis,al);
        
    // }
    
    // void countEach(){
    //     boolean vis[]=new boolean[n];
    //     int ans=0;
    //     for(int i=0;i<n;i++){
    //         if(!vis[i]){
    //             ArrayList<Integer> temp=new ArrayList<>();
    //             dfs1(i,vis,temp);
    //             ans++;
    //             System.out.println("\nGroup "+ans+":");
    //             for(int x:temp){
    //                 System.out.print(x+" ");
    //             }
    //         }
    //     }
    // }
    // void show(){
    //     for(int i=0;i<n;i++){
    //         System.out.print(par[i]+" ");
    //     }
    // }

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int q=sc.nextInt();
        DSUConn emp=new DSUConn(n);
        emp.getSize(0);
        while(q>0){
            String str1=sc.next();
            //String str[]=str1.split(" ");
            char arr[]=str1.toCharArray();
            if(arr[0]=='Q'){
                int x=arr[1]-'0';
                System.out.println("Size:"+emp.getSize(x));
            }
            else if(arr[0]=='C'){
                int x=arr[1]-'0';
                int y=arr[2]-'0';
                emp.union(x,y);
            }
            else
                System.out.println("Invalid operation!");
            q--;
        }
    }
}
