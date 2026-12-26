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
<h1>OnTopWeb # Tageswerte aktualisieren <% out.println(Version.getVersion()); %></h1>
<h3>Hilfe</h3>
</div>
<div id="logo">
 <img src="MyOggRadio.png" width="184" height="86"/>
</div>
<div id="mitte">
<p>
Die Werte vom gestrigen Tag in der Tabelle sammeln werden zusammengefasst und in die Tabelle tageswerte gestellt.
Zuerst wird in tageswerte gel&ouml;scht, dann eingef&uuml;gt.
Die Anzahl der gel&ouml;schten und eingef&uuml;gten S&auml;tze wird angezeigt.
</p>
</div>
<div id="meldung">
 <a href="impressum.jsp">Impressum</a>
</div>
</body>
</html>
