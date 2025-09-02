<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: user
  Date: 02/09/2025
  Time: 11:19 SA
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Student List</title>
    <style>
        body{
            display: flex;
            flex-direction: column;
            justify-content: center;
            align-items: center;
            gap: 20px;
        }
        table{
            width: 90%;
            border-collapse: collapse;
        }
        th{
            background-color: darkgreen;
            opacity: 0.6;
            color: white;
            height: 35px;
        }
        td{
            text-align: center;
        }
        tr:hover{
            background-color: darkgreen;
            opacity: 0.8;
            color: white;
        }
        #addBtn{
            width: 200px;
            height: 40px;
            line-height: 40px;
            background-color: darkgreen;
            opacity: 0.6;
            color: white;
            font-weight: 600;
            text-align: center;
            text-decoration: none;
            font-size: 16px;
            border-radius: 5px;
        }
        #editBtn{
            color: blue;
            text-decoration: underline;
        }
        #delBtn{
            color: red;
            text-decoration: underline;
        }
    </style>
</head>
<body>
    <h1>Student List</h1>
    <a href="/students/add" type="button" id="addBtn">Add New Student</a>
    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Email</th>
                <th>Score</th>
                <th>Is Studying</th>
                <th>Active</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="s" items="${students}" varStatus="loop">
                <tr>
                    <td>${loop.index + 1}</td>
                    <td>${s.studentName}</td>
                    <td>${s.email}</td>
                    <td>${s.ageMark}</td>
                    <td>${s.studying ? "Studying" : "No"}</td>
                    <td>
                        <a href="/students/edit/${s.id}" id="editBtn">Edit</a>
                        <a href="/students/delete/${s.id}" id="delBtn" onclick="confirm('Are you sure to delete this ?')">Delete</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

    <c:if test="${not empty message}">
        <script>
            alert(${message})
        </script>
    </c:if>
</body>
</html>
