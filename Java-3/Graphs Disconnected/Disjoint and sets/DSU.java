import java.util.*;
public class DSU {
    int par[];
    int n;
    public DSU(int n){
        this.n=n;
        par=new int[n];
        for(int i=0;i<n;i++){
            par[i]=i;
        }
    }
    void union1(int i,int j){
        int i1=Math.min(par[i],par[j]);
        int i2=Math.max(par[i],par[j]);
        if(i1==i2)
            return;
        if(i1!=i2){
            par[i1]=union2(i1,i2);
        }
    }
    int union2(int i1,int i2){
        if(i1==i2)
            return i1;
        return union2(i2,par[i2]);
    }
    int find(int i){
        if(par[i]==i)
            return i;
        return find(par[i]);
    }

    void query(){
        System.out.println("Enter two relations:");
        Scanner sc=new Scanner(System.in);
        int i1=find(sc.nextInt());
        int i2=find(sc.nextInt());
        if(i1!=i2)
            System.out.println("Not friends");
        else
            System.out.println("They are friends");

    }
    void count(){
        boolean vis[]=new boolean[n];
        int ans=0;
        for(int i=0;i<n;i++){
            if(!vis[i]){
                dfs(i,vis);
                ans++;
            }
        }
        System.out.println("No. of groups="+ans);
    }
    void dfs(int i,boolean vis[]){
        int i1=par[i];
        vis[i]=true;
        if(!vis[i1])
            dfs(i1,vis);
    }
    void dfs1(int i,boolean vis[],ArrayList<Integer> al){
        int i1=par[i];
            vis[i]=true;
            al.add(i);
            if(!vis[i1])
            dfs1(i1,vis,al);
        
    }
    
    void countEach(){
        boolean vis[]=new boolean[n];
        int ans=0;
        for(int i=0;i<n;i++){
            if(!vis[i]){
                ArrayList<Integer> temp=new ArrayList<>();
                dfs1(i,vis,temp);
                ans++;
                System.out.println("\nGroup "+ans+":");
                for(int x:temp){
                    System.out.print(x+" ");
                }
            }
        }
    }
    void show(){
        for(int i=0;i<n;i++){
            System.out.print(par[i]+" ");
        }
    }

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        DSU frnds=new DSU(n);

        while(true){
            System.out.println("\n1.Add friend relation\n2.Execute frnds or not\n3.No. of friendship groups\n4.No. of persons in each group\n5.Exit");
            int ch=sc.nextInt();
            frnds.show();
            switch(ch){
                case 1:
                    System.out.println("Enter two frnds:");
                    int i=sc.nextInt();
                    int j=sc.nextInt();
                    frnds.union1(i,j);
                    break;
                 case 2:
                     frnds.query();
                    break;
                case 3:
                    frnds.count();
                    break;
                case 4:
                    frnds.countEach();
                    break;
                case 5:return;
                default:
                    continue;
            }
        }
    }
}
