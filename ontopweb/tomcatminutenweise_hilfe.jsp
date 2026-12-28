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
<h1>OnTopWeb # Tomcat minutenweise <% out.println(Version.getVersion()); %></h1>
<h3>Hilfe</h3>
</div>
<div id="logo">
 <img src="MyOggRadio.png" width="184" height="86"/>
</div>
<div id="mitte">
<p>
Die Stunde wird jetzt nach Minuten aufgeschl&uuml;sselt.
Zu sehen sind pro Minute die Summe der Dauer in Millisekunden, die Summe der CPU in Millisekunden sowie die Anzahl Aufrufe.
Es werden nur Minuten angezeigt f&uuml;r die auch Aufrufe da sind.
</p>
</div>
<div id="meldung">
 <a href="impressum.jsp">Impressum</a>
</div>
</body>
</html>
