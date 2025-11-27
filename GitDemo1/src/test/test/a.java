package test.test;

import java.util.*;  
public class a{ 

	int rollno;  
	String name;  
	int age;  
	a(int rollno,String name,int age){  
		this.rollno=rollno;  
		this.name=name;  
		this.age=age;  
	}  

	public static void main(String args[]){  
		//Creating user-defined class objects  
		a s1=new a(101,"Sonoo",23);  
		a s2=new a(102,"Ravi",21);  
		a s3=new a(103,"Rahul",27); 
		a s4=new a(104,"Mohan",29);
		//creating arraylist  
		ArrayList<a> al=new ArrayList<a>();  
		al.add(s1);//adding Student class object  
		al.add(s2);  
		al.add(s3); 
		al.add(s4);
		
		for(a n:al)
		{
			System.out.println(n.name + " " + n.age + " " + n.rollno);
			
		}
		
		
		
		//Getting Iterator  
		Iterator itr=al.iterator();  
		//traversing elements of ArrayList object  
		while(itr.hasNext()){  
			a st=(a)itr.next();  
			System.out.println(st.rollno+" "+st.name+" "+st.age);  
		}  
	}  
}  