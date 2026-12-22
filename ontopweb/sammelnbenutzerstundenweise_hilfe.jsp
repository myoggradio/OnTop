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
<h1>OnTopWeb # Sammeln Benutzer stundenweise<% out.println(Version.getVersion()); %></h1>
<h3>Hilfe</h3>
</div>
<div id="logo">
 <img src="MyOggRadio.png" width="184" height="86"/>
</div>
<div id="mitte">
<p>
Hier sehen Sie in Form einer Tabelle die folgenden Werte: CPU Anzahl Benutzer Stunde. F&uuml;r den eingestellten Tag und Benutzer ist pro Stunde des Tages der durchschnittliche CPU Verbrauch in Sekunden und die Anzahl gesammelter Intervall in dieser Stunde aufgetragen.
</p>
</div>
<div id="meldung">
 <a href="impressum.jsp">Impressum</a>
</div>
</body>
</html>
