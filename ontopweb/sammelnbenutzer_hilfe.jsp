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
<h1>OnTopWeb # Sammeln summiert (Heute)<% out.println(Version.getVersion()); %></h1>
<h3>Hilfe</h3>
</div>
<div id="logo">
 <img src="MyOggRadio.png" width="184" height="86"/>
</div>
<div id="mitte">
<p>
Hier sehen Sie eine Tabelle. Die einzelnen Spalten sind Zeit, CPU, Memory, Anzahl und Benutzer. Es ist ein Sammel Intervall pro Eintrag dargestellt. Deswegen ist Anzahl immer 1. Benutzer ist der angeklickte Benutzer. CPU die Anzahl Sekunden in diesem Intervall. Per Default ist ein Intervall 15 Sekunden lang.
Memory ist wieder in Prozent des gesamten zur Verf&uuml;gung stehenden Speichers. Jede zweite Zeile ist der abgesetzte Befehl auf ca. 250 Stellen abgeschnitten.
</p>
</div>
<div id="meldung">
 <a href="impressum.jsp">Impressum</a>
</div>
</body>
</html>
