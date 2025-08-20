<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Pentagon Space - Application Form</title>
     <style>
        .success{
            color: green;
        }
        .error{
            color: red;
        }
    </style>
</head>
<body>

    <h2 style="text-align: center; color: #002366;">Pentagon Space</h2>
    <h3 style="text-align: center; color: #4169E1;">Application form</h3>

    <form action="signup" method="post" style="text-align: center;">
    <%String error=(String)request.getAttribute("error"); %>
    <%if(error!=null){ %>
    <h3 class="error" style="text-align: center;"><%=error %></h3>
    <%} %>
        <label>Enter your Name:</label><br>
        <input type="text" name="name"><br><br>

        <label>Enter the Phone number:</label><br>
        <input type="text" name="phone"><br><br>

        <label>Enter the Mail ID:</label><br>
        <input type="text" name="mail"><br><br>

        <label>Enter the Branch:</label><br>
        <input type="text" name="branch"><br><br>

        <label>Enter the Location:</label><br>
        <input type="text" name="location"><br><br>

        <label>Enter the password:</label><br>
        <input type="password" name="password"><br><br>

        <label>Confirm the password:</label><br>
        <input type="password" name="confirmPassword"><br><br>

        <input type="submit" value="create account" style="background-color: #007bff; color: white; padding: 8px 16px; border: none; cursor: pointer;"><br><br>

        <span>already have a account? <a href="login.jsp">login</a></span>
    </form>

</body>
	</html>
    