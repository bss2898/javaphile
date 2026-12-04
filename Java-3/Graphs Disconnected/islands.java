import java.util.*;
public class islands {
    public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            int m=sc.nextInt();
            int n=sc.nextInt();
            int arr[][]=new int[m][n];
            for(int i=0;i<m;i++){ 
                for(int j=0;j<n;j++){
                    arr[i][j]=sc.nextInt();
                }
            }
            int count=0;
            for(int i=0;i<m;i++){ 
                for(int j=0;j<n;j++){
                    if(arr[i][j]==1){
                        count++;
                        dfs(arr,i,j,m,n);
;                    }
                }
            }
            System.out.println("Islands:"+count);
    }
    static void dfs(int arr[][],int i,int j,int m,int n){
        if(i<0||j<0||i==m||j==n||arr[i][j]==0){
            return;
        }
        if(arr[i][j]==1){
            arr[i][j]=0;
        }
        dfs(arr,i+1,j,m,n);
        dfs(arr,i-1,j,m,n);
        dfs(arr,i,j-1,m,n);
        dfs(arr,i,j+1,m,n);
    }
}
