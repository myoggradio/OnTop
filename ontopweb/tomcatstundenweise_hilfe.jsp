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
<h1>OnTopWeb # Tomcat stundenweise <% out.println(Version.getVersion()); %></h1>
<h3>Hilfe</h3>
</div>
<div id="logo">
 <img src="MyOggRadio.png" width="184" height="86"/>
</div>
<div id="mitte">
<p>
Pro Tag - Datum &uuml;ber Formular einstellbar - wird je Stunde des Tages die Summe der Dauer aller Aufrufe im Tomcat in Millisekunden, die Summe der CPU Zeit in Millisekunden sowie die Anzahl Aufrufe angezeigt.
Anklickbar sind Datum(Stunde), SUM(Dauer) und Anzahl.
Datum(Stunde) f&uuml;hrt zur Minutenweise &Uuml;bersicht.
SUM(Dauer) schl&uuml;sselt nach IP-Adresse auf.
Anzahl zeigt alle Aufrufe in dieser Stunde an.
Eine Grafik ist ebenfalls verf&uuml;gbar.
</p>
</div>
<div id="meldung">
 <a href="impressum.jsp">Impressum</a>
</div>
</body>
</html>
