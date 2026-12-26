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
Hier sehen Sie ein Formular, in dem Sie eine Zahl eingeben k&ouml;nnen. Dies ist die Anzahl Tage, die Sie vom heutigen Tag gerechnet in die Vergangenheit gehen.
Unterhalb des Formulars ist eine Tabelle zu sehen. Diese hat die Spalten CPU, Memory, Anzahl und Benutzer. Die CPU ist der Durchschitt über alle gesammelten Intervalle zum Benutzer in Prozent einer CPU.
Während Memory das Maximum des Memories in Prozent des gesamten verf&uuml;gbaren Speichers ist. Dieser Wert kann daher 100 nicht &uuml;berschreiten. Anzahl ist die Anzahl der gesammelten Intervalle.
Die Sammeltask ist so eingestellt, das sie alle 15 Sekunden sammelt (einstellbar).
</p>
</div>
<div id="meldung">
 <a href="impressum.jsp">Impressum</a>
</div>
</body>
</html>
