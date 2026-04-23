<%@page contentType="text/html; charset=UTF-8" %>
<%@include file="../header.html" %>

<%@page import="bean.Product" %>

<%
// サーブレットで保存した "product" を取り出す
Product p=(Product)request.getAttribute("product"); 
%>

<%-- 箱からデータを取り出して表示 --%>
<%=p.getId() %> : <%=p.getName() %> : <%=p.getPrice() %><br>

<%@include file="../footer.html" %>