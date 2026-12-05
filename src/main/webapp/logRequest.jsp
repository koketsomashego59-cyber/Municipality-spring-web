<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%!
    // Escape user text before echoing it back into the page (prevents HTML/script injection)
    private static String h(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                .replace("\"", "&quot;").replace("'", "&#39;");
    }
%>
<%
    String rt = request.getParameter("requestType");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Enter a log request</title>
    </head>
    <body>
        <h1>Please fill in your details to a log request below.</h1>

        <p style="color:red;">${error}</p>

        <form action="${pageContext.request.contextPath}/LogRequestServlet" method="post">

            <label>Citizen First Name:</label>
            <input type="text" name="citizenFirstName" maxlength="50" placeholder="Nico"
                   value="<%= h(request.getParameter("citizenFirstName")) %>" required>
            <br><br>

            <label>Citizen Last Name:</label>
            <input type="text" name="citizenLastName" maxlength="50" placeholder="Mashego"
                   value="<%= h(request.getParameter("citizenLastName")) %>" required>
            <br><br>

            <label>Request Type:</label>
            <input type="radio" id="rates" name="requestType" value="Property Rates"
                   <%= "Property Rates".equals(rt) ? "checked" : "" %> required>
            <label for="rates">Property Rates</label>
            
             <input type="radio" id="infrastructure" name="requestType" value="Infrastructure"
                   <%= "Infrastructure".equals(rt) ? "checked" : "" %>>
            <label for="infrastructure">Infrastructure</label>
            
             <input type="radio" id="other" name="requestType" value="Other"
                   <%= "Other".equals(rt) ? "checked" : "" %>>
            <label for="other">Other</label>
            <br><br>
            <label for="description">Description:</label>
            <p>Please fill the description of your service request.
            <br>No more than 750 characters.</p>
            <textarea id="description" name="description" rows="8" cols="60" maxlength="750"
                      required><%= h(request.getParameter("description")) %></textarea>
            <br><br>

            <input type="hidden" name="status" value="Pending">

            <input type="submit">
            <input type="reset">
        </form>

        <p><a href="${pageContext.request.contextPath}/index.jsp">Home</a></p>
    </body>
</html>
