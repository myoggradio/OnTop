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
<h1>OnTopWeb # Tomcat IP <% out.println(Version.getVersion()); %></h1>
<h3>Hilfe</h3>
</div>
<div id="logo">
 <img src="MyOggRadio.png" width="184" height="86"/>
</div>
<div id="mitte">
<p>
Hier sieht man nach IP-Adresse aufgeschl&uuml;sselt die Stunde(Datum), die Dauer in Millisekunden, die CPU Zeit in Millisekunden und die Anzahl Aufrufe.
Anklickbar ist die IP-Adresse.
Dies f&uuml;hrt zur Detail Anzeige aller Aufrufe dieser IP-Adresse.
</p>
</div>
<div id="meldung">
 <a href="impressum.jsp">Impressum</a>
</div>
</body>
</html>
