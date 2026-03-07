<%@ page language="java" %>
<%
    HttpSession sess = request.getSession(false);
    if (sess != null) sess.invalidate();
    response.sendRedirect("index.jsp");
%>
