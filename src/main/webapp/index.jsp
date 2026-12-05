<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Your Smart System</title>
    </head>
    <body>
        <h1>You're Smart Municipal Management System</h1>
        <h4>Hello!</h4>
        <p>Made to receive citizens service delivery request.
  
        </p>
        <ul>
            <li><a href="${pageContext.request.contextPath}/LogRequestServlet?action=new">Log your request here.</a></li>
            <li><a href="${pageContext.request.contextPath}/LogRequestServlet">Manage previous requests here.</a></li>
        </ul>
    </body>
</html>
