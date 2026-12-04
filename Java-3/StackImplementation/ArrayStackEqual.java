import java.util.*;

class StackArray1{
	int arr[];
	int top1,top2;
	int n,mid;

	public StackArray1(int n){
		arr=new int[n];
		this.n=n;
		mid=n/2;
		top1=-1;
		top2=n;
	}

	void push(int x,int stn){
		if(stn==1){
			if(top1<mid-1){
				arr[++top1]=x;
			}
			else
				System.out.println("Stack1 Overflow");
		}
		else{
			if(top2>mid){
				arr[--top2]=x;
			}
			else
				System.out.println("Stack2 Overflow");
		}
	}

	int pop(int stn){
		if(stn==1){
			if(top1>=0)
				return arr[top1--];
			else
				return -1;
		}
		else{
			if(top2<n)
				return arr[top2++];
			else
				return -1;
		}
	}

	int top(int stn){
		if(stn==1){
			if(top1>=0)
				return arr[top1];
			else
				return -1;
		}
		else{
			if(top2<n)
				return arr[top2];
			else
				return -1;
		}
	}

	boolean Empty(int stn){
		if(stn==1)
			return top1==-1;
		else
			return top2==n;
	}

	void traverse(int stn){
		if(stn==1){
			System.out.println("Stack 1:");
			for(int i=0;i<=top1;i++)
				System.out.print(arr[i]+" ");
		}
		else{
			System.out.println("Stack 2:");
			for(int i=n-1;i>=top2;i--)
				System.out.print(arr[i]+" ");
		}
		System.out.println();
	}

	void traverse(int stn1,int stn2){
		traverse(1);
		traverse(2);
	}
}

class ArrayStackEqual{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);

		System.out.println("Enter array size:");
		int n=sc.nextInt();

		StackArray1 st=new StackArray1(n);

		while(true){
			System.out.println("\nChoose Stack\n1.Stack1\n2.Stack2\n3.Exit");
			int stn=sc.nextInt();

			if(stn==3)
				return;

			System.out.println("\n1.Push\n2.Pop\n3.Top\n4.Check Empty\n5.Traverse\n6.Traverse both\nEnter:");
			int ch=sc.nextInt();

			switch(ch){
				case 1:
					System.out.println("Enter element:");
					int x=sc.nextInt();
					st.push(x,stn);
					break;

				case 2:
					int elem=st.pop(stn);
					if(elem==-1)
						System.out.println("Empty stack");
					else
						System.out.println(elem);
					break;

				case 3:
					if(st.Empty(stn))
						System.out.println("Empty stack");
					else
						System.out.println(st.top(stn));
					break;

				case 4:
					if(st.Empty(stn))
						System.out.println("Stack is empty");
					else
						System.out.println("Stack is not empty");
					break;

				case 5:
					st.traverse(stn);
					break;

				case 6:
					st.traverse(1,2);
					break;
			}
		}
	}
}