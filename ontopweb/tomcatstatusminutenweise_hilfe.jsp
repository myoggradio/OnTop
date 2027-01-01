<!doctype html>
<html lang="de">
<head>
<%@ page import="common.*,java.util.*" %>
<%@ page pageEncoding="UTF-8"%>
<meta http-equiv="content-type" content="text/html; charset=UTF-8">
<link href="tageswertesummiert.css" rel="stylesheet" type="text/css" />
</head>
<body>
<div id="kopf" class="center">
<h1>OnTopWeb # <% out.println(Version.getVersion()); %></h1>
<h3>Tomcat Status Codes minutenweise</h3>
<h3>Hilfe</h3>
</div>
<div id="logo">
 <img src="MyOggRadio.png" width="184" height="86"/>
</div>
<div id="mitte">
<p>
Hier sehen Sie f&uuml;r einen Status Code, einen Tag und eine Stunde eine Tabelle mit den Feldern Datum(Minute), SUM(Dauer), SUM(CPU) und Anzahl.
Datum(Minute) ist die Minute von 00 bis 59. Die beiden Summen sind jeweils in Millisekunden.
Anzahl ist anklickbar und führt zur Detail&uuml;bersicht.
</p>
</div>
<div id="meldung">
 <a href="impressum.jsp">Impressum</a>
</div>
</body>
</html>
