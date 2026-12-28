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
<h1>OnTopWeb # Tomcat Interval <% out.println(Version.getVersion()); %></h1>
<h3>Hilfe</h3>
</div>
<div id="logo">
 <img src="MyOggRadio.png" width="184" height="86"/>
</div>
<div id="mitte">
<p>
Hier wird je Aufruf im Tomcat eine Doppelzeile angezeigt.
In der ersten Zeile sind Datum, Dauer in Millisekunden, CPU Zeit, IP-Adresse des Aufrufenden und der HTTP-Statuscode angezeigt.
Statuscode sind beispielsweise: 200 Alles ok, 302 Die Seite ist temporär woanders, 404 Seite nicht gefunden.
In der Zweiten Zeile steht der aufgerufene Pfad im Tomcat ohne Parameter.
Anklickbar ist der Pfad. Es werden alle Aufrufe des Tages zu diesem Pfad angezeigt.
</p>
</div>
<div id="meldung">
 <a href="impressum.jsp">Impressum</a>
</div>
</body>
</html>
