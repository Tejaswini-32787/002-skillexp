package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import model.Students;
import model.StudentsManager;

@WebServlet("/InsertServlet")
public class InsertServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter pw = response.getWriter();

        try {
            int rollno = Integer.parseInt(request.getParameter("T1"));
            String name = request.getParameter("T2");
            String dept = request.getParameter("T3");

            Students s = new Students(rollno, name, dept);
            StudentsManager sm = new StudentsManager();

            String msg = sm.insertStudent(s);

            pw.print("<h3 style='color:green'>" + msg + "</h3>");

        } catch (Exception e) {
            pw.print("<h3 style='color:red'>Error: " + e.getMessage() + "</h3>");
        }
    }
}
