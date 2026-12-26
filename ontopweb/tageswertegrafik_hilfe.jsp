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
<h1>OnTopWeb # Tageswerte Grafik <% out.println(Version.getVersion()); %></h1>
<h3>Hilfe</h3>
</div>
<div id="logo">
 <img src="MyOggRadio.png" width="184" height="86"/>
</div>
<div id="mitte">
<p>
In diesem Balkendiagramm ist das Datum gegen die CPU aufgetragen. Der Benutzer ist ebenfalls angezeigt. 
Die CPU ist die Tagessumme aller Intervalle f&uuml;r den Benutzer in Prozent einer CPU.
</p>
</div>
<div id="meldung">
 <a href="impressum.jsp">Impressum</a>
</div>
</body>
</html>
