import java.util.*;

class Target{
    static int count=0;

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);

        String tar=sc.nextLine();
        String pattern=sc.nextLine();

        StringBuilder sb=new StringBuilder(tar);

        find(tar,pattern,sb,0);

        System.out.println("Count="+count);
    }

    static void find(String tar,String patt,StringBuilder sb,int pos){

        if(sb.length()==0){
            count++;
            return;
        }

        if(pos>=patt.length()){
            return;
        }

        if(patt.charAt(pos)==sb.charAt(0)){
            StringBuilder temp=new StringBuilder(sb);

            temp.deleteCharAt(0);

            find(tar,patt,temp,pos+2);
        }

        find(tar,patt,sb,pos+1);
    }
}