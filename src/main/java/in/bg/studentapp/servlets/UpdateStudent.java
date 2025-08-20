package in.bg.studentapp.servlets;

import java.io.IOException;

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
@WebServlet("/UpdateStudent")
public class UpdateStudent extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		studentDAO sdao=new studentDAOimpl();
		HttpSession session=req.getSession(false);
		Student s=(Student)session.getAttribute("student");
		s.setName(req.getParameter("name"));
		s.setPhone(Long.parseLong(req.getParameter("phone")));
		s.setMail(req.getParameter("mail"));
		s.setBranch(req.getParameter("branch"));
		s.setLocation(req.getParameter("location"));
		boolean res=sdao.updateStudent(s);
		if(res) {
			session.setAttribute("student", s);
			session.setAttribute("success", "Data Updated successfully!!");
			RequestDispatcher rd=req.getRequestDispatcher("UpdateStudent.jsp");
			rd.forward(req, resp);
		}
		else {
			session.setAttribute("error", "Failed to update data!!");
			RequestDispatcher rd=req.getRequestDispatcher("dashboard.jsp");
			rd.forward(req, resp);
		}
	}
}
