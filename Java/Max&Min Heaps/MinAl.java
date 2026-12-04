import java.util.*;

class Student{
	int roll;
	String name,dept;
	double cgpa;
	public Student(int roll,String name,String dept,double cgpa){
		this.roll=roll;
		this.name=name;
		this.dept=dept;
		this.cgpa=cgpa;
	}
}

class MinCGPA implements Comparator<Student>{
	public int compare(Student s1,Student s2){
		if(s1.cgpa==s2.cgpa)
		return 0;
		else if(s1.cgpa<s2.cgpa)
		return 1;
		else
		return -1;
	}
}

public class MinAl{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of student records:");
		int n=sc.nextInt();
		ArrayList<Student> list=new ArrayList<>();
		for(int i=1;i<=n;i++){
			System.out.println("Record "+i+" (roll name dept cgpa):");
			int r=sc.nextInt();
			String nm=sc.next();
			String dp=sc.next();
			double c=sc.nextDouble();
			list.add(new Student(r,nm,dp,c));
		}
		PriorityQueue<Student> pq=new PriorityQueue<>(new MinCGPA());
		pq.addAll(list);
		System.out.println("\nStudents in descending order of CGPA:");
		while(!pq.isEmpty()){
			Student s=pq.poll();
			System.out.println("Roll:"+s.roll+" Name:"+s.name+" Dept:"+s.dept+" CGPA:"+s.cgpa);
		}
		sc.close();
	}
}
