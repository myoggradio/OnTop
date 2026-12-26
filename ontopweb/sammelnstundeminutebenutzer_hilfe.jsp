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
<h1>OnTopWeb # Sammeln Stunde Minute Benutzer<% out.println(Version.getVersion()); %></h1>
<h3>Hilfe</h3>
</div>
<div id="logo">
 <img src="MyOggRadio.png" width="184" height="86"/>
</div>
<div id="mitte">
<p>
Dies ist die Detail&uuml;bersicht f&uuml;r eine Minute am Tag. Angezeigt werden alle gesammelten Intervalle in dieser Minute.
Zeit, CPU, Memory, Anzahl, Benutzer und Befehl werden angezeigt.
Anzahl ist immer eins, da sich jede Doppelzeile auf genau ein Intervall bezieht.
</p>
</div>
<div id="meldung">
 <a href="impressum.jsp">Impressum</a>
</div>
</body>
</html>
