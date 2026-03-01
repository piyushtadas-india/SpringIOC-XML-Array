package com.piyuandjava;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext("piyu.xml");

		

		Student s1 =  context.getBean("s1",Student.class); // without type casting
		s1.display();

		
		  Student s2 = (Student) context.getBean("s2"); // with type casting
		  s2.display();
		  
		  Student s3 = (Student) context.getBean("s3"); 
		  s3.display();
		 
	}
}
