import java.util.Scanner;


class CounterClock{
	public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
		int m=sc.nextInt();
		int n=sc.nextInt();
		int arr[][]=new int[m][n];
		for(int i=0;i<m;i++){
			for(int j=0;j<n;j++){
				arr[i][j]=sc.nextInt();
			}
		}
		/*for(int i=0;i<m;i++){
			for(int j=0;j<n;j++){
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}*/
		System.out.println("Counter Clockwise traversal:");
		
		printSesame(arr,m,n);
	}
	static void printSesame(int arr[][],int m,int n){
		int down=m-1;
		int up=0;
		int left=0;
		int right=n-1;
		
		while(up<=down&&left<=right){
			int travRow=up;
			while(travRow<=down){
				System.out.print(arr[travRow][left]+" ");
				travRow++;
			}
			left++;
			
			int travCol=left;
			while(travCol<=right){
				System.out.print(arr[down][travCol]+" ");
				travCol++;	
			}
			down--;
			if(left<=right){
				travRow=down;
				while(travRow>=up){
					System.out.print(arr[travRow][right]+" ");
					travRow--;
				}
				right--;
			}
			
			if(up<=down){
				travCol=right;
				while(travCol>=left){
					System.out.print(arr[up][travCol]+" ");
					travCol--;
				}
				up++;
			}
			
			
		}
	}
}