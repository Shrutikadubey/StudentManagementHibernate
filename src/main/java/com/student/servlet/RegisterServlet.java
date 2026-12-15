package com.student.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.student.dao.StudentDAO;
import com.student.model.Student;

@WebServlet("/Register")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public RegisterServlet() {
        super();
        // TODO Auto-generated constructor stub
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		RequestDispatcher dispatcher = request.getRequestDispatcher("index.html");
		dispatcher.forward(request, response);
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String gender = request.getParameter("gender");
		String course = request.getParameter("course");
		int duration = Integer.parseInt(request.getParameter("duration"));
		double fee = Double.parseDouble(request.getParameter("fee"));
		if (name.trim().isEmpty()&& email.trim().isEmpty()&&gender.isEmpty()&&course.isEmpty()&&duration<0&&fee<0
				) {
			response.sendRedirect("Register");
		}
		else {
			StudentDAO dao = new StudentDAO();
			boolean isSaved =dao.saveStudent(new Student(0, name, email, gender, course, duration, fee));
			PrintWriter out=response.getWriter();
			out.println("<script type='text/javascript'>");
	        if (isSaved) {
	            out.println("alert('Student Registered Successfully!');");
	            out.println("window.location.href = 'Success';");
	        } else {
	            out.println("alert('Registration Failed! Please try again.');");
	            out.println("window.location.href = 'Register';");
	        }
	        out.println("</script>");
		}
	}

}
