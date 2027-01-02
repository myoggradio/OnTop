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
<h3>Hilfe</h3>
</div>
<div id="logo">
 <img src="MyOggRadio.png" width="184" height="86"/>
</div>
<div id="mitte">
<p>
OnTop besteht aus drei Komponenten.
</p>
<p>
(1) Einem Java Batch, der als Linux Service permanent l&auml;uft und Daten sammelt. Diese werden in eine Postgresql Datenbank geschrieben.
</p>
<p>
(2) Ein Tomcat Filter, der im Tomcat Daten sammelt und direkt in die Datenbank schreibt.
</p>
<p>
(3) Dieser Webanwendung, die Daten anzeigt. 
Diese werden als Text oder JFreeChart Diagramm dargestellt.
Zu jeder Seite gibt es eine eigene Hilfe.
</p>
<p>
Daten werden in vier Postgresql Tabellen gesammelt. Im einzelnen:<br/>
(1) tomcatraw - Hier schreibt der Tomcat Filter bei jedem Aufruf im Tomcat, der eine Mindestdauer hat, eine Zeile.<br/>
Die Felder der Tabelle sind:<br/>
datum char(20) - Das Ende Datum in der Form yyyy-MM-dd--HH-mm-ss.<br/>
dauer integer - Die Dauer des Aufrufs in Millisekunden.<br/>
pfad varchar(255) - Der Pfad des Aufrufs z.B.: /ontopweb/hilfe.jsp.<br/>
ip varchar(255) - Die IP-Adresse des Aufrufenden. Das Sammeln der IP-Adressen l&auml;&szlig;t sich abschalten.<br/>
status integer - Der HTTP Status Code. Z.B. 200 wenn alles ok ist.<br/>
cpu integer - Der CPU Verbrauch des Aufrufs in Millisekunden.<br/>
(2) sammeln - Wird vom Linux Service ontop bef&uuml;llt. Per Default wird alle 15 Sekunden pro Verbraucher, der einen Mindest Verbrauch an CPU hat, eine Zeile geschrieben.<br/>
Die Felder der Tabelle sind:<br/>
zeit timestamp - Der Zeitpunkt des Sammelns.<br/>
cpu double - Der CPU Verbrauch in Prozent einer CPU. Hat ein Rechner mehr als eine CPU kann hier auch mehr als 100 stehen.<br/>
mem double - Der prozentuale Anteil am Memory. Kann also nicht mehr als 100 werden.<br/>
benutzer char(8) - Der Linux User.<br/>
befehl varchar(255) - Der ausgef&uuml;hrte Befehl. <br/>
(3) cpuraw - Wird vom Linux Service ontop bef&uuml;llt. Per Default wird alle 15 Sekunden eine Zeile geschrieben.<br/>
Die Felder der Tabelle sind:<br/>
zeit timestamp - Der Zeitpunkt des Sammelns.<br/>
cpu double - Der gesamte CPU Verbrauch im vergangenen Intervall.<br/>
(4) tageswerte - Einmal am Tag werden die Daten von sammeln zusammengefasst und in diese Tabelle gestellt.<br/>
Die Felder der Tabelle sind:<br/>
zeit date - Das Tagesdatum der zusammengefassten Datens&auml;tze.<br/>
anzahl integer - Die Anzahl der zusammengefassten Eintr&aumlge aus sammeln.<br/>
cpu double - Der Durchschnitt der zusammengefassten Eint&auml;ge.<br/>
benutzer char(8) - Der Linux Benutzer wird nicht &uuml;ber mehrere Benutzer zusammengefasst.<br/>
befehl varchar(255) - Ebenfalls nicht zusamengefasst.<br/> 
</p>
</div>
<div id="meldung">
 <a href="impressum.jsp">Impressum</a>
</div>
</body>
</html>
