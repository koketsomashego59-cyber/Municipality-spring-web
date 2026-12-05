<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List, Model.Data"%>
<%!
    private static String h(Object o) {
        if (o == null) return "";
        return o.toString().replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                .replace("\"", "&quot;").replace("'", "&#39;");
    }
%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>View Logs</title>
    </head>
    <body>
        <h3>Recently Added Logs</h3>

        <p style="color:green;">${message}</p>

        <table border="1" cellpadding="6">
            <tr>
                <th>Request ID</th>
                <th>Citizen First Name</th>
                <th>Citizen Last Name</th>
                <th>Request Type</th>
                <th>Description</th>
                <th>Status</th>
                <th>Action</th>
            </tr>
<%
    @SuppressWarnings("unchecked")
    List<Data> residents = (List<Data>) request.getAttribute("residents");
    if (residents == null || residents.isEmpty()) {
%>
            <tr><td colspan="7">No resident logs yet.</td></tr>
<%
    } else {
        for (Data r : residents) {
%>
            <tr>
                <td><%= h(r.getRequestId()) %></td>
                <td><%= h(r.getCitizenFirstName()) %></td>
                <td><%= h(r.getCitizenLastName()) %></td>
                <td><%= h(r.getRequestType()) %></td>
                <td><%= h(r.getDescription()) %></td>
                <td><%= h(r.getStatus()) %></td>
                <td>
                    <form action="${pageContext.request.contextPath}/LogRequestServlet" method="post"
                          onsubmit="return confirm('Delete this log request?');">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="<%= r.getRequestId() %>">
                        <input type="submit" value="Delete">
                    </form>
                </td>
            </tr>
<%
        }
    }
%>
        </table>

        <p><a href="${pageContext.request.contextPath}/LogRequestServlet?action=new">Create A New Log Request</a></p>
        <p><a href="${pageContext.request.contextPath}/index.jsp">Home</a></p>
    </body>
</html>
