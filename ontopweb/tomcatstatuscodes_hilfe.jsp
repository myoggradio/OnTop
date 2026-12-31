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
<h1>OnTopWeb # Tomcat Status Codes <% out.println(Version.getVersion()); %></h1>
<h3>Hilfe</h3>
</div>
<div id="logo">
 <img src="MyOggRadio.png" width="184" height="86"/>
</div>
<div id="mitte">
<p>
F&uuml;r den &uuml;ber das Formular eingestellte Datum werden pro Status Code die Anzahl, die Summe der Dauer und Summe der CPU Zeit &uuml;ber einen Tag in Tabellenform angezeigt. Anklickbar sind Anzahl und Datum. Anzahl f&uuml;hrt zur Detail &Uuml;bersicht und Datum zur Stundenweise &Uuml;bersicht. 
</p>
</div>
<div id="meldung">
 <a href="impressum.jsp">Impressum</a>
</div>
</body>
</html>
