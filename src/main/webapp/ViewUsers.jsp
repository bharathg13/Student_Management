<%@page import="in.bg.studentapp.dao.studentDAOimpl"%>
<%@page import="in.bg.studentapp.dao.studentDAO"%>
<%@page import="java.util.ArrayList"%>
<%@page import="in.bg.studentapp.dto.Student"%>

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Student Management</title>
  <link
href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.1/dist/css/bootstrap.min.css"
    rel="stylesheet">
</head>
<body>
<%Student s=(Student)request.getSession().getAttribute("student"); %>
<%
if (s == null) {
    response.sendRedirect("login.jsp");
    return;
}
%>
<div class="container mt-4">
    <h1 class="text-center mb-4">View Users</h1>
</div>
        
        <%studentDAO sdao=new studentDAOimpl(); %>
        <%ArrayList<Student> users=(ArrayList<Student>)sdao.getStudent(); %>
        <table class="table table-hover">
          <thead>
            <tr>
              <th>Id</th>
              <th>Name</th>
              <th>Branch</th>
	      	  <th>Location</th>
	      	  <th>Action</th>
            </tr>
          </thead>
          <tbody>
          <%if(users!=null && !users.isEmpty()){ %>
          <%for(Student s2:users){ %>
          	<tr>
          		<td><%=s2.getId() %></td>
          		<td><%=s2.getName() %></td>
          		<td><%=s2.getBranch() %></td>
          		<td><%=s2.getLocation() %></td>
          		<td>
    <form action="deleteUser" method="post" style="display:inline;">
      <input type="hidden" name="id" value="<%=s2.getId()%>">
      <input type="submit" class="btn btn-danger btn-sm" value="Delete" onclick="return confirm('Are you sure you want to delete this student?');">
    </form>
  </td>
          	</tr>
          	<%} %>
          	<%} %>  
         </tbody>
        </table>
    </div>
</div>
</body>
</html>