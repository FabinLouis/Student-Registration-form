package com.StudentListForm;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;




public class AddStudentListt extends HttpServlet {	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws  IOException {

		int id= Integer.parseInt(req.getParameter("eID"));
		String name= req.getParameter("eName");
		String age= req.getParameter("eAge");
		System.out.println(id+"\t"+ name+"\t"+ age );
		
		try (Connection con=DBCon.getConnection();
			PreparedStatement ps = con.prepareStatement("INSERT INTO studentlist VALUES(?, ?, ?)")){
			ps.setInt(1, id);
			ps.setString(2, name);
			ps.setString(3,age);
			ps.executeUpdate();
			int a = ps.executeUpdate();
System.out.println(ps.executeUpdate());
			if(a==1)System.out.println("done");else System.out.println("failed");
			
			
		} catch (Exception e) {
//			e.printStackTrace();
			System.out.println("Add student list failed!!!!!!!!!");
		}
		res.sendRedirect("ViewStudent");
//	res.getWriter().print("Done");

	}

}
