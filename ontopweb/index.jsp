<!doctype html>
<html lang="de">
<head>
<%@ page import="common.*,java.util.*" %>
<%@ page pageEncoding="UTF-8"%>
<meta http-equiv="content-type" content="text/html; charset=UTF-8">
<link href="index.css" rel="stylesheet" type="text/css" />
</head>
<body>
<div id="kopf" class="center">
<h3>OnTopWeb # <% out.println(Version.getVersion()); %></h3>
</div>
<div id="logo">
 <img src="MyOggRadio.png" width="184" height="86"/>
</div>
<div id="mitte">
<a href="cpugrafisch.jsp">CPU Heute grafisch</a><br/>
<a href="sammelnsummiert.do">Sammeln summiert (Heute)</a><br/>
<a href="tageswertesummiert.do">Tageswerte summiert</a><br/>
<a href="sammelnstundenweise.do">Sammeln stundenweise (Heute)</a><br/>
<a href="memorytop10.do">Memory Top 10 (Heute)</a><br/>
<a href="cputop10.do">CPU Top 10 (Heute)</a><br/>
<hr/>
<a href="verwaltung.jsp">Verwaltung</a><br/>
<hr/>
<a href="tomcatstundenweise.do">Tomcat Monitoring</a><br/>
</div>
<div id="meldung">
<%
 HttpServletRequest hrequest = (HttpServletRequest) request;
 String ip = hrequest.getRemoteAddr();
%<
 <a href="impressum.jsp">Impressum</a>#<a href="hilfe.jsp">Hilfe</a><br/>
 Deine IP-Adresse: <% out.println(ip); %> <br/>
</div>
</body>
</html>
