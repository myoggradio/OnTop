<!doctype html>
<html lang="de">
<head>
<%@ page import="common.*,java.util.*" %>
<%@ page pageEncoding="UTF-8"%>
<meta http-equiv="content-type" content="text/html; charset=UTF-8">
<link href="index.css" rel="stylesheet" type="text/css" />
</head>
<%
 String meldung = (String)session.getAttribute("meldung");
%>
<body>
<div id="kopf" class="center">
<h3>OnTopWeb Tageswerte aktualisieren # <% out.println(Version.getVersion()); %></h3>
</div>
<div id="logo">
 <img src="MyOggRadio.png" width="184" height="86"/>
</div>
<div id="mitte">
<%
 out.println(meldung);
%>
</div>
<div id="meldung">
 <a href="impressum.jsp">Impressum</a>#<a href="tageswerteaktualisieren_hilfe.jsp">Hilfe</a>
</div>
</body>
</html>
