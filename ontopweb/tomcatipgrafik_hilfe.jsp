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
<h1>OnTopWeb # Tomcat IP Grafik <% out.println(Version.getVersion()); %></h1>
<h3>Hilfe</h3>
</div>
<div id="logo">
 <img src="MyOggRadio.png" width="184" height="86"/>
</div>
<div id="mitte">
<p>
In der angezeigten Tortengrafik ist f&uuml;r jede IP-Adresse im Stundenintervall die Dauer aufgetragen.
Die Anzahl der IP-Adressen ist auf sieben beschr&auml;nkt.
</p>
</div>
<div id="meldung">
 <a href="impressum.jsp">Impressum</a>
</div>
</body>
</html>
