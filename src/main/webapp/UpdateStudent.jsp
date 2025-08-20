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
    <h3 style="text-align: center; color: #4169E1;">Update Data</h3>

    <form action="UpdateStudent" method="post" style="text-align: center;">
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

        <input type="submit" value="Update" style="background-color: #007bff; color: white; padding: 8px 16px; border: none; cursor: pointer;"><br><br>
		<a href="dashboard.jsp">
            <button type="button" 
                    style="background-color: #007bff; color: white; padding: 8px 16px; border: none; cursor: pointer;">
                Back
            </button>
        </a>
    </form>

</body>
	</html>
    