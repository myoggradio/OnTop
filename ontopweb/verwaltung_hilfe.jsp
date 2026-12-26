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
<h1>OnTopWeb # Verwaltung <% out.println(Version.getVersion()); %></h1>
<h3>Hilfe</h3>
</div>
<div id="logo">
 <img src="MyOggRadio.png" width="184" height="86"/>
</div>
<div id="mitte">
<p>
OnTop sammelt Daten in vier verschiedenen Postgresql Tabellen.<br/>
(1) sammeln<br/>
Hier wird alle 15 Sekunden (Zeitraum einstellbar) TOP aufgerufen ausgewertet und in diese Tabelle geschrieben.<br/>
(2) tageswerte<br/>
Einmal am Tag oder &uuml;ber die Verwaltung wird sammeln zusammengefasst und hier reingeschrieben.<br/>
(3) cpuraw<br/>
Ebenfalls alle 15 Sekunden wird hier der gesamte CPU Verbrauch reingeschrieben. Es werden nur Befehle ber&uuml;cksichtigt, 
die einen einstellbaren Mindestwert &uuml;berschreiten.<br/>
(4) tomcatraw<br/>
Hier schreibt der Tomcat Filter rein.<br/> 
</p>
</div>
<div id="meldung">
 <a href="impressum.jsp">Impressum</a>
</div>
</body>
</html>
