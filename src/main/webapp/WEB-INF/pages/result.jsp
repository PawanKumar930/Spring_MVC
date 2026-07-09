<%@ page isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee List</title>

<style>
table{
    border-collapse: collapse;
    width: 80%;
    margin: auto;
}
th,td{
    border:1px solid black;
    padding:10px;
    text-align:center;
    color: black;
}
th{
    background-color:#f2f2f2;
}
h2{
    text-align:center;
}
</style>

</head>
<body>

<h2>Employee Details</h2>

<table>

<tr>
    <th>Employee ID</th>
    <th>Employee Name</th>
    <th>Department</th>
    <th>Experience</th>
    <th>Salary</th>
    <th>Opretion</th>
</tr>

<c:forEach var="emp" items="${empList}">
<tr>
    <td>${emp.employeeId}</td>
    <td>${emp.employeeName}</td>
    <td>${emp.department}</td>
    <td>${emp.experience}</td>
    <td>${emp.empSalary}</td>
    <td><a href="edit_employee?empid=${emp.employeeId}"><img src="${pageContext.request.contextPath}/images/edit.png" alt="Logo"  width="20 height="20"></a>&nbsp &nbsp 
         <a onclick="return confirm('Are you sure to delete Employee with ID ${emp.employeeId}?')" href="delete?empid=${emp.employeeId}"><img src="${pageContext.request.contextPath}/images/delete.png" alt="Logo"  width="20" height="20"></a></td>
    
    
</tr>

</c:forEach>

</table>
 <h2>${resultmsg}</h2>
</body>
</html>