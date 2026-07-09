<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Employee Update Form</title>
</head>
<body>

<h2>Employee Update Form</h2>

<form:form action="edit_employee" method="post" modelAttribute="employee">

    <table>
        
        <tr>
            <td>Employee ID:</td>
            <td>
                <form:input path="employeeId" readonly="true"/>
            </td>
        </tr>
        <tr>
            <td>Employee Name:</td>
            <td>
                <form:input path="employeeName"/>
            </td>
        </tr>

        <tr>
            <td>Employee Salary:</td>
            <td>
                <form:input path="empSalary"/>
            </td>
        </tr>

		<tr>
            <td>Employee Experience:</td>
            <td>
                <form:input path="experience"/>
            </td>
        </tr>

        <tr>
            <td>Employee Department:</td>
            <td>
                <form:input path="department"/>
            </td>
        </tr>

        <tr>
            <td colspan="2">
                <input type="submit" value="Save Employee"/>
                <input type="reset" Value="Cancel">
            </td>
        </tr>
    </table>

</form:form>

</body>
</html>