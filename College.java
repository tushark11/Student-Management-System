package com.service;
import com.model.*;

public class College {

	
		public Student getStudData()
		{
			Student s=new Student();
			s.rollno=22135;
			s.name="Tushar Kapadnis";
			s.address="Ravet";
			return s;
		}
		public MultipleStudent getMultiStuData()
		{
			MultipleStudent ms=new MultipleStudent();
			ms.s1.rollno=22134;
			ms.s1.name="Rushabh Banchare";
			ms.s1.address="Gurudwara Chowk";
			ms.s2.rollno=22137;
			ms.s2.name="Himanshu Wadaskar";
			ms.s2.address="Ravet";
			return ms;
		}
}
