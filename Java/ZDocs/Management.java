import java.util.*;
class Stores{
    HashMap<String,Integer> create(){
        HashMap<String,Integer> prods=new HashMap<>();
        Scanner sc=new Scanner(System.in);
        int c=1;
        System.out.println("Enter product details(Product Name and price) and type 'end' to exit");
        while(true){
            System.out.print("Enter product "+c+" details:");
            String name=sc.next();
            if(name.equals("end"))break;
            int price=sc.nextInt();
            prods.put(name,price);
            c++;
        }
        return prods;
    }
}

public class Management{
    
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        HashMap<Integer,HashMap<String,Integer>> storesAll=new HashMap<>();
        while(true){
            System.out.println("Choose below options");
            System.out.println("1.Add store and products\n2.Perform operations\n3.Exit\nChoice:");
            int ch=sc.nextInt();
            if(ch==1){
                System.out.println("Enter storeID(3-digits)");
                int id=sc.nextInt();
                if(id<100||id>999){
                    System.out.println("Wrong ID format");
                    continue;
                }
                Stores st=new Stores();
                HashMap<String,Integer> pr=st.create();
                storesAll.put(id,pr);
            }
            else if(ch==2){
                System.out.println("\nOperation Menu:\n1.Details of a Store and products in it\n2.Highest price in a given store\n3.The product in each store\n4.Main Menu\nChoice:");
                int ch1=sc.nextInt();
                switch(ch1){
                    case 1:StoreDetails(storesAll);
                        break;//Check
                    case 2:HighestPrice(storesAll);
                        break;
                    case 3:FindProd(storesAll);
                        break;
                    default:break;
                }
            }
            else 
                return;
        }
        
    }
    public static void StoreDetails(HashMap<Integer,HashMap<String,Integer>> hm){
        Scanner sc=new Scanner(System.in);
            System.out.println("Enter Store ID:");
            int id=sc.nextInt();
            System.out.println();
            HashMap<String,Integer> store=hm.get(id);
            Set<String> s1=store.keySet();

            System.out.println("StoreID="+id+" details");
            for(String prod:s1)
                System.out.println(prod+" "+store.get(prod));
            System.out.println();
        }
    public static void HighestPrice(HashMap<Integer,HashMap<String,Integer>> hm){
            Scanner sc=new Scanner(System.in);
            System.out.println("Enter Store ID:");
            int id=sc.nextInt();
            System.out.println();
            HashMap<String,Integer> store=hm.get(id);
            Set<String> s1=store.keySet();
            int high=0;
            String HProd=new String();
            for(String prod:s1){
                if(store.get(prod)>high){
                    high=store.get(prod);
                    HProd=prod;
                }
            }
            System.out.println("Product with highes price in "+id+" store is "+HProd+" with price "+high);
    }

    public static void FindProd(HashMap<Integer,HashMap<String,Integer>> hm){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter product you want to search");
        String prod=sc.next();
        Set<Integer> s1=hm.keySet();
        for(Integer st:s1){
            HashMap<String,Integer> store=hm.get(st);

            if(store.containsKey(prod))
                System.out.println("Store Id:"+st);
        }
    }
}


/*Working menu
1.Adding stores and products with store class
 
*/