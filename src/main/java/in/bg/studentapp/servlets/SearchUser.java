package in.bg.studentapp.servlets;

import java.io.IOException;
import java.util.ArrayList;

import in.bg.studentapp.dao.studentDAO;
import in.bg.studentapp.dao.studentDAOimpl;
import in.bg.studentapp.dto.Student;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/searchUser")
public class SearchUser extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		studentDAO sdao=new studentDAOimpl();
		HttpSession session=req.getSession(false);
		Student s=(Student)session.getAttribute("student");
		
		if(s!=null) {
			String name=req.getParameter("name");
			ArrayList<Student> users=sdao.getStudent(name);
			if(users != null) {
				session.setAttribute("users", users);
				RequestDispatcher rd=req.getRequestDispatcher("dashboard.jsp");
				rd.forward(req, resp);
			}
			else {
				session.setAttribute("error","Failed to get Students List");
				RequestDispatcher rd=req.getRequestDispatcher("dashboard.jsp");
				rd.forward(req, resp);
			}
		}
		else {
			session.setAttribute("error", "Session Expired!");
			RequestDispatcher rd=req.getRequestDispatcher("login.jsp");
			rd.forward(req, resp);
			
		}
		
	}
}
