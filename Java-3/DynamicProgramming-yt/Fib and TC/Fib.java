import java.util.Scanner;
class Fib{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a=0,b=1;
        //two mem and tabular\
        //Mem is 2^n complexity
        long startTime = System.nanoTime();
        fibtabu(n);// Method to measure
        long endTime = System.nanoTime();
        long enddur=endTime-startTime;
        System.out.println("Tabular time:"+enddur);
        long st=System.nanoTime();
        int ans=fibmem(n, new int[n+1]);
        System.out.println("memoization:"+ans);
        long end=System.nanoTime();
         System.out.println("Memoization time:"+end);
        
        
    }
    static int fibmem(int n,int mem[]){
        if(n<=2) {
            return 1;
        }
        if(mem[n] != 0) {
            return mem[n];
        }

        mem[n] = fibmem(n-2, mem) + fibmem(n-1, mem);
        return mem[n];
    }
    static int fibrec(int n) {
        if(n<=2){
            return 1;
        }
        return fibrec(n-2)+fibrec(n-1);
    }
    static void fibtabu(int n){
        if(n<=2){
            System.out.println("1");
            return;
        }
        int fibarr[]=new int[n];
        fibarr[0]=0;
        fibarr[1]=1;
        System.err.print("Tabular 0 1 ");
        for(int i=2;i<n;i++){
            fibarr[i]=fibarr[i-1]+fibarr[i-2];
            System.err.print(fibarr[i]+" ");
        }
    }
}

//The n 
/*
n=?
 consider for memozation the time complexity is 2^n because we are calling the function twice for each n and for tabular the time complexity is O(n) because we are filling the array of size n once.
 but then space complexity is not 2^n because we are not storing all the values in the array
 and also during function call the stack used the max depth only one after another
 call see the screenshots for better understanding

SORRY ABOVE methos is plain recursion not memoization it is sometiing like this

 for methos 
 void power(n){
    if(n==0){
        return;
    }
    power(n-2);
    power(n-2);
}
    time complexity=O(2^n)
    space= O(n/2)
********************************************************************************************************************************
Core ComparisonFeatureMemoizationTabulationStrategyTop-down (Main problem \(\rightarrow \) Subproblems).Bottom-up (Subproblems \(\rightarrow \) Main problem).ExecutionRecursive function calls.Iterative loops.OverheadHigher due to call stack operations.Lower since it avoids recursive overhead.Subproblem SolvingSolves only required subproblems.Solves all subproblems sequentially.Stack Overflow RiskYes, if recursion tree goes too deep.No, runs fully within standard loop execution.How to ChooseChoose Memoization when your problem space contains subproblems that do not all need to be explored to reach the final solution.Choose Tabulation when every subproblem needs to be solved anyway, as the loop structure runs significantly faster by skipping stack maintenance.If you are interested, I can show you how to optimize Tabulation space complexity to \(O(1)\) or explain how the recursive call stack impacts memory usage. Let me know how you would like to proceed!

*/