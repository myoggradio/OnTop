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
</div>
<div id="meldung">
 <a href="impressum.jsp">Impressum</a>
</div>
</body>
</html>
