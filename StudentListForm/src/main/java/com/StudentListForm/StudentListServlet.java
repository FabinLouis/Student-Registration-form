package com.StudentListForm;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
public class StudentListServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        PrintWriter out = res.getWriter();
        res.setContentType("text/html");

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Student List</title>");
        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css' rel='stylesheet'>");
        out.println("</head>");
        out.println("<body class='bg-light'>");

        out.println("<div class='container mt-5'>");
        out.println("<h2 class='text-center mb-4'>📋 Student List</h2>");

        out.println("<table class='table table-bordered table-striped text-center'>");
        out.println("<thead class='table-dark'>");
        out.println("<tr><th>ID</th><th>Name</th><th>Age</th><th>Actions</th></tr>");
        out.println("</thead>");
        out.println("<tbody>");

        try (Connection con = DBCon.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM studentlist")) {

            while (rs.next()) {
                int id = rs.getInt("id");
                out.println("<tr>");
                out.println("<td>" + id + "</td>");
                out.println("<td>" + rs.getString("sName") + "</td>");
                out.println("<td>" + rs.getString("sAge") + "</td>");
                out.println("<td>");
                out.println("<a href='editStudent?id=" + id + "' class='btn btn-sm btn-primary me-2'>Edit</a>");
                out.println("<a href='deleteStudent?id=" + id + "' class='btn btn-sm btn-danger'>Delete</a>");
                out.println("</td>");
                out.println("</tr>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<tr><td colspan='4' class='text-danger'>Error: " + e.getMessage() + "</td></tr>");
        }

        out.println("</tbody>");
        out.println("</table>");

        out.println("<div class='text-center mt-3'>");
        out.println("<a href='index.html' class='btn btn-secondary'>🏠 Home</a>");
        out.println("</div>");

        out.println("</div>");
        out.println("<script src='https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js'></script>");
        out.println("</body>");
        out.println("</html>");
    }
}

