import java.util.*;
class Student{
    String name;
    int uid;
    double cgpa;
    public Student(String name,int uid,double cgpa){
        this.name=name;
        this.uid=uid;
        this.cgpa=cgpa;
    }
}

class StudComparator implements Comparator<Student>{
    public int compare(Student s1,Student s2){
        if(s1.cgpa<s2.cgpa)
            return 1;
        else if(s1.cgpa>s2.cgpa)
            return -1;
        else{
            String sname1=s1.name;
            String sname2=s2.name;
            if(check(sname1,sname2))
                return -1;
            else if(check(sname2,sname1))
                return 1;
            else{
                if(s1.uid<s2.uid)
                    return -1;
                else
                    return 1;
            }
        }
    }
    static boolean check(String s1,String s2){
        int l1=s1.length();
        int l2=s2.length();
        int i=0,j=0;
        while(i<l1&&j<l2){
            if(s1.charAt(i)<s2.charAt(j))
                return true;
            else if(s1.charAt(i)>s2.charAt(j))
                return false;
            i++;j++;
        }
        return l1<l2;
    }
}

class Students{
    static Scanner sc=new Scanner(System.in);
    public static void main(String args[]){
        Comparator<Student> comparator=new StudComparator();
        PriorityQueue<Student> pq=new PriorityQueue<>(comparator);
        int n=sc.nextInt();
        sc.nextLine();
        while(n-->0){
            String s1=sc.nextLine();
            String s11[]=s1.split("\\s+");
            if(s11[0].equals("SERVED")){
                if(!pq.isEmpty())
                    pq.poll();
            }
            if(s11[0].equals("ENTER")){
                String name=s11[1];
                double gp=Double.parseDouble(s11[2]);
                int uid=Integer.parseInt(s11[3]);
                Student stud=new Student(name,uid,gp);
                pq.add(stud);
            }
        }
        while(!pq.isEmpty()){
            System.out.println(pq.poll().name);
        }
    }
}