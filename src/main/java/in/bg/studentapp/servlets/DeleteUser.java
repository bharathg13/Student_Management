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

@WebServlet("/deleteUser")
public class DeleteUser extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    	studentDAO sdao = new studentDAOimpl();
    	HttpSession session = req.getSession(false);
    	Student s=(Student)session.getAttribute("student");
    	int id;
    	try {
    	    id = Integer.parseInt(req.getParameter("id"));
    	} catch (NumberFormatException e) {
    	    resp.sendRedirect("dashboard.jsp");
    	    return;
    	}


        
        boolean deleted = sdao.deleteStudent(id);

        
        if (deleted) {
            session.setAttribute("success", "User deleted successfully.");
            RequestDispatcher rd=req.getRequestDispatcher("dashboard.jsp");
            rd.forward(req, resp);
        } else {
            session.setAttribute("error", "Failed to delete user.");
            RequestDispatcher rd=req.getRequestDispatcher("dashboard.jsp");
            rd.forward(req, resp);
        }

        // Reload updated user list
        Student s1 = (Student) session.getAttribute("student");
        if (s1 != null && s1.getId() == 1) {
            ArrayList<Student> users = sdao.getStudent(); // all users
            session.setAttribute("users", users);
        }

        resp.sendRedirect("dashboard.jsp");
    }
}

