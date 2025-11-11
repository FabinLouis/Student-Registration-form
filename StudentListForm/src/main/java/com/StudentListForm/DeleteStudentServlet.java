package com.StudentListForm;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class DeleteStudentServlet extends HttpServlet{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int id = Integer.parseInt(req.getParameter("id"));
		try (Connection con = DBCon.getConnection();
			 PreparedStatement ps = con.prepareStatement("DELETE FROM studentlist WHERE id=?")){
			ps.setInt(1, id);
			ps.executeUpdate();
			
		} catch (Exception e) {
			System.out.println("Delete fialed!!!!");
		}
		resp.sendRedirect("ViewStudent");
	}

}
