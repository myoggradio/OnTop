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
<h1>OnTopWeb # CPU Heute grafisch<% out.println(Version.getVersion()); %></h1>
<h3>Hilfe</h3>
</div>
<div id="logo">
 <img src="MyOggRadio.png" width="184" height="86"/>
</div>
<div id="mitte">
<p>
Auf dieser Seite wird eine mit JFreeChart generierte Grafik angezeigt. Auf der x-Achse ist die Zeit aufgetragen, auf der y-Achse die CPU in Prozent einer CPU.
Wenn der Rechner mehrere CPU hat, kann auch ein Wert gro&szlig;er 100 angezeigt werden. Bei mir sind es Beispielsweise 4 CPU also geht die y-Achse bis 400.
Die Uhrzeit wird nur korrekt dargestellt, wenn im Linux und in der Postgresql Datenbank die richtige Zeitzone eingestellt ist. F&uuml;r Linux lautet der Befehl "sudo timedatectl set-timezone Europe/Berlin". 
Im psql stellt man die Zeitzone mittels "SET TIME ZONE 'Europe/Berlin';" ein. Aber Vorsicht! Haben Sie Anwendungen die eine andere Zeitzone ben&ouml;tigen, funktionieren diese evtl. nicht mehr richtig.
&Uuml;ber das Formular oberhalb der Grafik kann man tageweise in der Zeit zur&uuml;ck gehen. Hier ist die Anzahl Tage anzugeben, die man in die Vergangenheit will.
</p>
</div>
<div id="meldung">
 <a href="impressum.jsp">Impressum</a>
</div>
</body>
</html>
