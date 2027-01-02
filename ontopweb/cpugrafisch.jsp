<!doctype html>
<html lang="de">
<head>
<%@ page import="common.*,java.util.*" %>
<%@ page pageEncoding="UTF-8"%>
<meta http-equiv="content-type" content="text/html; charset=UTF-8">
<link href="tageswertesummiert.css" rel="stylesheet" type="text/css" />
</head>
<%
 int tageminus = 0;
 Object obj = session.getAttribute("grafischtageminus");
 if (obj != null) tageminus = (int)obj;
 String cpudatum = (String)session.getAttribute("cpudatum");
%>
<body>
<div id="kopf" class="center">
<h1>OnTopWeb # <% out.println(Version.getVersion()); %></h1>
<h3>CPU Heute graphisch</h3>
</div>
<div id="logo">
 <img src="MyOggRadio.png" width="184" height="86"/>
</div>
<div id="mitte">
<form action="cpugrafisch.do">
    <label for="tage">Heute - </label> 
    <input type="text" name="grafischtageminus" id="grafischtageminus" maxlength="4" value="<% out.println("" + tageminus); %>">
    <button type="submit">Senden</button><% out.println(" " + cpudatum); %>
</form>
<img src="kurve.png">
</div>
<div id="meldung">
 <a href="impressum.jsp">Impressum</a>#<a href="cpugrafisch_hilfe.jsp">Hilfe</a>
</div>
</body>
</html>
