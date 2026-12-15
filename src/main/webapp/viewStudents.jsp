<%@page import="com.student.model.Student"%>
<%@page import="java.util.List"%>
<%@page import="com.student.dao.StudentDAO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
StudentDAO dao = new StudentDAO();
List<Student> list = dao.getAllStudent();
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>All Registered Student</title>
<style>
    body { font-family: Arial, sans-serif; margin: 30px; background-color: #f4f7f6; }
    h2 { color: #333; }
    .top-bar { display: flex; justify-content: space-between; align-items: center; margin-bottom: 15px; }
    .add-btn { background-color: #28a745; color: white; padding: 8px 14px; text-decoration: none; border-radius: 4px; }
    table { width: 100%; border-collapse: collapse; background: #fff; box-shadow: 0 2px 8px rgba(0,0,0,0.1); }
    th, td { padding: 12px; border: 1px solid #ddd; text-align: left; }
    th { background-color: #007bff; color: white; }
    tr:nth-child(even) { background-color: #f9f9f9; }
    .edit-btn { color: #007bff; text-decoration: none; margin-right: 10px; font-weight: bold; }
    .delete-btn { color: #dc3545; text-decoration: none; font-weight: bold; }
</style>
</head>
<body>
<%
if(list==null||list.isEmpty()){
	%>
	<h1>No Data found !!</h1>
	<%
}
else{
	%>
	<table>
        <thead>
          <tr>
            <th>Student ID</th>
            <th>Name</th>
            <th>Gender</th>
            <th>Email</th>
            <th>Course</th>
            <th>Duration</th>
            <th>Fee</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
		<% for(Student student :list){
			%>
          <tr>
            <td><%=student.getStudentId() %></td>
            <td><%=student.getName() %></td>
            <td><%=student.getGender() %></td>
            <td><%=student.getEmail() %></td>
            <td><%=student.getCourse() %></td>
            <td><%=student.getDuration() %></td>
            <td><%=student.getFee() %></td>
            
            <td class="action-links">
                <a href="EditCar?id=<%= student.getStudentId() %>" class="edit-btn">Edit</a>
                <a href="DeleteCar?carId=<%= student.getStudentId() %>" 
                   class="delete-btn" 
                   onclick="return confirm('Are you sure you want to delete this car?');">Delete</a>
            </td>
          </tr>
        <%  
		}
		%>
        </tbody>
      </table>
	<%
}
%>
</body>
</html>