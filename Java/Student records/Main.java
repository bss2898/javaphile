	import java.util.*;

	class Student{
		int rollno,total;
		String sname,branch;
		double cgpa;
		public Student(int no,int tot,String name,String br,double gp){
			rollno=no;
			total=tot;
			sname=name;
			branch=br;
			cgpa=gp;
		}
		 @Override
		public String toString() {
        return rollno + " " + total + " " + sname + " " + branch + " " + cgpa;
		}
	}

	class SortByNo implements Comparator<Student>{
			public int compare(Student s1,Student s2){
					if(s1.rollno==s2.rollno)
						return 0;
					else if(s1.rollno>s2.rollno)
						return 1;
					else
						return -1;
			}
	}
	
	/*class SortByBR implements Comparator<Student>{
			public int compare(Student s1,Student s2){
					if(s1.branch==s2.branch)
						return 0;
					else if(s1.branch<s2.branch)
						return 1;
					else
						return -1;
			}
	}*/

	class SortByName implements Comparator<Student>{
			public int compare(Student s1,Student s2){
					if(s1.sname.compareTo(s2.sname)==0)
					return 0;
					else if(s1.sname.compareTo(s2.sname)>0)
						return 1;
					else 
						return -1;
			}	
	}
	class SortByBR implements Comparator<Student>{
			public int compare(Student s1,Student s2){
					if(s1.branch.compareTo(s2.branch)==0)
					return 0;
					else if(s1.branch.compareTo(s2.branch)>0)
						return 1;
					else 
						return -1;
			}	
	}
	
	class SortByGPA implements Comparator<Student>{
			public int compare(Student s1,Student s2){
					if(s1.cgpa==s2.cgpa)
						return 0;
					else if(s1.cgpa<s2.cgpa)
						return 1;
					else
						return -1;
			}
	}

	class Main{
		public static void main(String []args){
				Scanner sc=new Scanner(System.in);
				System.out.print("Enter number of records:");
				int c=sc.nextInt();
				ArrayList<Student> sl=new ArrayList<>();
				System.out.println("Enter Details of records(no,tot,name,br,gp):");
				for(int i=0;i<c;i++){
					System.out.print("Student"+(i+1)+":");
						int rol=sc.nextInt();
						int tot=sc.nextInt();
						String name=sc.next();
						String br=sc.next();
						double gp=sc.nextDouble();
						Student s1=new Student(rol,tot,name,br,gp);
						sl.add(s1);
				}
				
				for(Student s:sl){
					//System.out.println(s);
					System.out.println(s.rollno+" "+s.total+" "+s.sname+" "+s.branch+" "+s.cgpa+" ");
				}
				/*Collections.sort(sl,new SortByNo());
				System.out.println("After sorting by rollno:");
				for(Student s:sl){
					System.out.println(s.rollno+" "+s.total+" "+s.sname+" "+s.branch+" "+s.cgpa+" ");
				}*/
				/*Collections.sort(sl,new SortByTotal());
				System.out.println();
				System.out.println("After sorting by Total:");
				for(Student s:sl){
					System.out.println(s.rollno+" "+s.total+" "+s.sname+" "+s.branch+" "+s.cgpa+" ");
				}*/
				/*Collections.sort(sl,new SortByName());
				System.out.println();
				System.out.println("After sorting by Names:");
				for(Student s:sl){
					System.out.println(s.rollno+" "+s.total+" "+s.sname+" "+s.branch+" "+s.cgpa+" ");
				}*/
				/*Collections.sort(sl,new SortByBR());
				System.out.println();
				System.out.println("After sorting by Branch:");
				for(Student s:sl){
					System.out.println(s.rollno+" "+s.total+" "+s.sname+" "+s.branch+" "+s.cgpa+" ");
				}*/
				Collections.sort(sl,new SortByGPA());
				System.out.println();
				System.out.println("After sorting by GPA(desc):");
				for(Student s:sl){
					System.out.println(s.rollno+" "+s.total+" "+s.sname+" "+s.branch+" "+s.cgpa+" ");
				}
				
		}
	}

