package com.controller;

import com.model.MultipleStudent;
import com.model.Student;
import com.service.College;

public class University {

	public static void main(String[] args) {
		
		
		College c=new College();
		Student st=c.getStudData();
		System.out.println(st.rollno+" "+st.name+" "+st.address);
		
		MultipleStudent mst=c.getMultiStuData();
		System.out.println(mst.s1.rollno+" "+mst.s1.name+" "+mst.s1.address);
		System.out.println(mst.s2.rollno+" "+mst.s2.name+" "+mst.s2.address);
	}

}
