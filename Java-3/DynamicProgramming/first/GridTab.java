import java.util.*;	

class GridTab{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter grid size");
		int m=sc.nextInt();
		int n=sc.nextInt();
		int ans=travel(m,n);
		System.out.println("To reach bottom right cell possible steps are="+ans); 
	}
	//Right diagonal also
	static int travel(int m,int n){
		if(m==0||n==0)
			return 0;
		else if(m==1||n==1)
			return 1;
		int [][]grid=new int[m][n];
		for(int i=0;i<n;i++)
			grid[0][i]=1;
		for(int i=0;i<m;i++)
			grid[i][0]=1;
		for(int i=1;i<m;i++){
			for(int j=1;j<n;j++){
				grid[i][j]=grid[i-1][j]+grid[i][j-1]+grid[i-1][j-1];
			}
		}
		return grid[m-1][n-1];
	}
}