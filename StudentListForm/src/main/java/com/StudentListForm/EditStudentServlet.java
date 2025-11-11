package com.StudentListForm;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;



	/**
	 * 
	 */


public class EditStudentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        PrintWriter out = resp.getWriter();
        resp.setContentType("text/html");

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Edit Student</title>");
        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css' rel='stylesheet'>");
        out.println("</head>");
        out.println("<body class='bg-light'>");

        out.println("<div class='container mt-5'>");
        out.println("<h2 class='text-center mb-4'>✏️ Edit Student Details</h2>");

        try (Connection con = DBCon.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM studentlist WHERE id=?")) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                out.println("<form action='UpdateStudent' method='post' class='card p-4 shadow-sm'>");

                out.println("<div class='mb-3'>");
                out.println("<label class='form-label'>ID</label>");
                out.println("<input type='text' class='form-control' name='id' readonly value='" + id + "'>");
                out.println("</div>");

                out.println("<div class='mb-3'>");
                out.println("<label class='form-label'>Name</label>");
                out.println("<input type='text' class='form-control' name='name' value='" + rs.getString("sName") + "'>");
                out.println("</div>");

                out.println("<div class='mb-3'>");
                out.println("<label class='form-label'>Age</label>");
                out.println("<input type='number' class='form-control' name='age' value='" + rs.getShort("sAge") + "'>");
                out.println("</div>");

                out.println("<button type='submit' class='btn btn-success w-100'>Update Student</button>");
                out.println("</form>");
            } else {
                out.println("<div class='alert alert-danger text-center'>Student not found</div>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<div class='alert alert-danger text-center'>Edit failed: " + e.getMessage() + "</div>");
        }

        out.println("<div class='text-center mt-3'>");
        out.println("<a href='index.html' class='btn btn-secondary'>🏠 Back to Home</a>");
        out.println("</div>");

        out.println("</div>");
        out.println("<script src='https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js'></script>");
        out.println("</body>");
        out.println("</html>");
    }
}