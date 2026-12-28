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
<h1>OnTopWeb # Tomcat Detail <% out.println(Version.getVersion()); %></h1>
<h3>Hilfe</h3>
</div>
<div id="logo">
 <img src="MyOggRadio.png" width="184" height="86"/>
</div>
<div id="mitte">
<p>
Zur ausgew&auml;hlten IP-Adresse werden alle Aufrufe angezeigt. Zu sehen sind neben dem Pfad im Tomcat Datum, Dauer in Millisekunden, CPU Zeit in Millisekunden, IP-Adresse und Status Code.
Anklickbar ist der Pfad. Es werden alle Aufrufe des Tages zu diesem Pfad angezeigt.
</p>
</div>
<div id="meldung">
 <a href="impressum.jsp">Impressum</a>
</div>
</body>
</html>
