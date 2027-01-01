<!doctype html>
<html lang="de">
<head>
<%@ page import="common.*,java.util.*" %>
<%@ page pageEncoding="UTF-8"%>
<meta http-equiv="content-type" content="text/html; charset=UTF-8">
<link href="index.css" rel="stylesheet" type="text/css" />
</head>
<body>
<div id="kopf" class="center">
<h3>OnTopWeb Verwaltung # <% out.println(Version.getVersion()); %></h3>
</div>
<div id="logo">
 <img src="MyOggRadio.png" width="184" height="86"/>
</div>
<div id="mitte">
<a href="altedatenloeschen.do">Alte Daten l&ouml;schen (&Auml;lter 1 Jahr)</a><br/>
<a href="tageswerteaktualisieren.do">Tageswerte aktualisieren (f&uuml;r ungeduldige)</a><br/>
<a href="vacuum.do">Vacuum f&uuml;r Tabellen durchf&uuml;hren</a><br/>
<a href="reindex.do">Reindex f&uuml;r Tabellen durchf&uuml;hren</a><br/>
<a href="statistiken.do">Statistiken</a><br/>
</div>
<div id="meldung">
 <a href="impressum.jsp">Impressum</a>#<a href="verwaltung_hilfe.jsp">Hilfe</a>
</div>
</body>
</html>
