package com.StudentListForm;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class UpdateStudentServlet extends HttpServlet{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {


		int id= Integer.parseInt(req.getParameter("id"));
		String name= req.getParameter("name");
		String age= req.getParameter("age");
		
		try (Connection con = DBCon.getConnection();
				PreparedStatement stmt = con.prepareStatement("UPDATE studentlist SET sName=?, sAge=? WHERE id = ?;") )
			{
			stmt.setInt(3, id);
			stmt.setString(1, name);
			stmt.setString(2, age);
			stmt.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Update Failed!!!!!!!!!!");
		}
		res.sendRedirect("ViewStudent");
		
		
	}

}
