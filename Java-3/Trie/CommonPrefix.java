import java.util.*;
class TrieNode{
    TrieNode child[];
    int c;
    int lc;
    boolean isLeaf;
    TrieNode(){
        child=new TrieNode[26];
        isLeaf=false;
        c=0;
        lc=0;
    }
}
class Trie{
    TrieNode root;
    Trie(){
        root=new TrieNode();
    }
    void insert(String str){
        TrieNode curr=root;
        for(char x:str.toCharArray()){
            if(curr.child[x-'a']==null){
                curr.child[x-'a']=new TrieNode();
            }
            curr.child[x-'a'].c++;
            curr=curr.child[x-'a'];
        }
        curr.isLeaf=true;
        curr.lc++;
    }

    boolean search(String str){
        TrieNode curr=root;
        for(char x:str.toCharArray()){
            if(curr.child[x-'a']==null){
                return false;
            }
            curr=curr.child[x-'a'];
        }
        return curr.isLeaf;
    }
    boolean preSearch(String str){
        TrieNode curr=root;
        for(char x:str.toCharArray()){
            if(curr.child[x-'a']==null){
                return false;
            }
            curr=curr.child[x-'a'];
        }
        return true;
    }
    int strCount(String str){
        TrieNode curr=root;
        for(char x:str.toCharArray()){
            if(curr.child[x-'a']==null){
                return 0;
            }
            curr=curr.child[x-'a'];
        }
        if(!curr.isLeaf)
            return 0;
        return curr.lc;
    }
    int preCount(String str){
        TrieNode curr=root;
        for(char x:str.toCharArray()){
            if(curr.child[x-'a']==null){
                return 0;
            }
            curr=curr.child[x-'a'];
        }
        return curr.c;
    }
}

class CommonPrefix{

    static String findPreTrie(int n,String arr[]){
        Trie Dict=new Trie();
        int k=0;
        while(k<n){
            Dict.insert(arr[k]);
            k++;
        }
        StringBuffer sb=new StringBuffer();
        TrieNode curr=Dict.root;
        while(true){
            int c=0; 
            int last=-1;
            for(int i=0;i<26;i++){
                if(curr.child[i]!=null){
                    c++;
                    last=i;
                }
            }
            if(c!=1){
                break;
            }
            sb.append((char)(last+'a'));
            curr=curr.child[last];
        }
        return sb.toString();
    }

    static String findPre(int n,String arr[]){
        Arrays.sort(arr);
        int i=0;
        String one=arr[0];
        String two=arr[n-1];
        int len=-1;
        while(i<one.length()&&i<two.length()&&one.charAt(i)==two.charAt(i)){
            i++;
            len++;
        }
        if(len==-1)
            return new String();
        String ans=one.substring(0,len+1);
        return ans;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number of strings:");
        int num=sc.nextInt();
        String arr[]=new String[num];
        for(int i=0;i<num;i++){
            arr[i]=sc.next().trim();
        }
        String ans=findPre(num,arr);
        String ans1=findPreTrie(num,arr);
        if(ans1.length()==0)
            System.out.println("No common prefix");
        else
            System.out.println("Prefix:"+ans1);
        if(ans.length()==0)
            System.out.println("No common prefix");
        else
            System.out.println("Prefix:"+ans);
    }
}