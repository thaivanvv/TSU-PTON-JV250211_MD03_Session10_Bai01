<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%--
  Created by IntelliJ IDEA.
  User: user
  Date: 02/09/2025
  Time: 12:40 CH
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Add Student</title>
    <style>
        body{
            display: flex;
            justify-content: center;
            align-items: center;
        }
        form{
            display: flex;
            flex-direction: column;
            gap: 10px;
            padding: 15px;
            width: 300px;
        }
        button{
            background-color: darkgreen;
            opacity: 0.6;
            color: white;
            border-radius: 5px;
        }
    </style>
</head>
<body>
    <form:form modelAttribute="student" action="${pageContext.request.contextPath}/students/add" method="post">
        <h1>Add new student</h1>
        <form:label path="studentName">Name: </form:label>
        <form:input path="studentName"/>
        <form:errors path="studentName" cssClass="error"/>

        <form:label path="email">Email: </form:label>
        <form:input path="email"/>
        <form:errors path="email" cssClass="error"/>

        <form:label path="ageMark">Score: </form:label>
        <form:input path="ageMark"/>
        <form:errors path="ageMark" cssClass="error"/>

        <form:label path="studying">isStudying: </form:label>
        <form:radiobutton path="studying" value="true"/> Studying
        <form:radiobutton path="studying" value="false"/> No

        <input type="submit" value="Create"/>
    </form:form>
</body>
</html>
