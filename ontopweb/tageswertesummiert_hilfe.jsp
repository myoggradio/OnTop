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
<h1>OnTopWeb # Tageswerte summiert <% out.println(Version.getVersion()); %></h1>
<h3>Hilfe</h3>
</div>
<div id="logo">
 <img src="MyOggRadio.png" width="184" height="86"/>
</div>
<div id="mitte">
<p>
Die Sammel Task sammelt im 15 Sekunden Takt (einstellbar) und schreibt in die Postgresql Tabelle sammeln. Einmal am Tag werden die Eint&auml;ge zusammengefasst und in die Tablle tageswerte gestellt.
Das SQL dazu:<br/>
insert into tageswerte select current_date - 1,count(*),sum(cpu),benutzer,befehl from sammeln where date(timezone('Europe/Berlin',zeit)) = current_date - 1 group by benutzer,befehl;<br/>
Aus tageswerte wird hier eine Tabelle erzeugt. Die Spalten sind CPU, Anzahl und Benutzer. CPU ist die durchschnittliche CPU über alle Tage. Ebenso ist Anzahl die komplette Anzahl aller gesammelten Intervalle. Anklickbar sind Anzahl und Benutzer. Anzahl f&uuml;hrt zur Tages&uuml;bersicht und Benutzer zu allen Befehlen desselben.
</p>
</div>
<div id="meldung">
 <a href="impressum.jsp">Impressum</a>
</div>
</body>
</html>
