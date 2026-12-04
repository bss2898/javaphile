import java.util.*;

class StackArray1{
	int arr[];
	int top1,top2;
	int n;
	public StackArray1(int n){
		arr=new int[n];
		top1=-1;
		top2=n;
		this.n=n;
	}
	
	void push(int x,int stn){
		if(stn==1){
			if(top1<top2-1){
				arr[++top1]=x;
			}
			//write exception
		}
		else{
			if(top1<top2-1)
				arr[--top2]=x;
		}
	}
	int pop(int stn){
		if(stn==1){
			if(top1>=0){
				int ele=arr[top1--];
				return ele;
			}
			else 
				return -1;
			//write exception
		}
		else{
			if(top2<=n-1){
				int ele=arr[top2++];
				return ele;
			}
			else 
				return -1;
		}
	}
	int top(int stn){
		if(stn==1){
			if(top1>=0){
				int ele=arr[top1];
				return ele;
			}
			else 
				return -1;
			//write exception
		}
		else{
			if(top2<=n-1){
				int ele=arr[top2];
				return ele;
			}
			else 
				return -1;
		}
	}
	boolean Empty(int stn){
		if(stn==1){
			if(top1>=0){
				return false;
			}
			else 
				return true;
		}
		else{
			if(top2<=n-1){
				return false;
			}
			else 
				return true;
		}
		//return false;
	}
	
	void traverse(int stn){
		if(stn==1){
			int temp1=0;
			System.out.println("Stack 1:");
			while(temp1<=top1){
				System.out.print(arr[temp1++]+" ");
			}
		}
		else{
			//use arr.length-1; 
			int temp2=n-1;
			System.out.println("Stack 2:");
			while(temp2>=top2){
				System.out.print(arr[temp2--]+" ");
			}
		}
	}
	void traverse(int stn1,int stn2){
		int temp1=0;
			System.out.println("Stack 1:");
			while(temp1<=top1){
				System.out.print(arr[temp1++]+" ");
			}
		int temp2=n-1;
			System.out.println("Stack 2:");
			while(temp2>=top2){
				System.out.print(arr[temp2--]+" ");
			}
	}
	
	
}
class ArrayStack{
	public static void main(String args[]){
		System.out.println("ENter array size:");
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		StackArray1 st=new StackArray1(n);
		while(true){
			System.out.println("1.Stack\n2.Stack");
			int stn=sc.nextInt();
			if(stn==1){
			System.out.println("\n1.Push\n2.Pop\n3.Top\n4.Check Empty\n5.Traverse\n6.Travrse both\n7.Exit\nEnter:");
			int ch=sc.nextInt();
			switch(ch){
				case 1:System.out.println("Enter element:");
						int x=sc.nextInt();
						st.push(x,stn);
						break;
				case 2:int elem=st.pop(stn);
					if(elem==-1)
						System.out.println("Empty stack");
					else
						System.out.println("\n"+elem);
					break;
				case 3:if(st.Empty(stn))
							System.out.println("Empty stack");
						else
							System.out.println(st.top(stn));
				case 4:
				if(st.Empty(stn))
					System.out.println("Stack is empty");
				else 
					System.out.println("Stack is not empty");
					break;
				case 5:st.traverse(stn);
				break;
				case 6:if(st.Empty(stn))
					System.out.println("Stack is empty");
				else 
					st.traverse(1,2);
				break;
				default:continue;
			}
			}
			else if(stn==2){
				System.out.println("\n1.Push\n2.Pop\n3.Top\n4.Check Empty\n5.Traverse\n6.Travrse both\n7.Exit\nEnter:");
			int ch1=sc.nextInt();
			switch(ch1){
				case 1:System.out.println("Enter element:");
						int x=sc.nextInt();
						st.push(x,stn);
						break;
				case 2:int elem=st.pop(stn);
					if(elem==-1)
						System.out.println("Empty stack");
					else
						System.out.println("\n"+elem);
					break;
				case 3:if(st.Empty(stn))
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
				case 5:st.traverse(stn);
				break;
				case 6:if(st.Empty(stn))
					System.out.println("Stack is empty");
				else 
					st.traverse(1,2);
				break;
				default:continue;
			}
			
		}
		else 
				return;	
			}
		}

	}


