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
<h1>OnTopWeb # Sammeln Stundenweise <% out.println(Version.getVersion()); %></h1>
<h3>Hilfe</h3>
</div>
<div id="logo">
 <img src="MyOggRadio.png" width="184" height="86"/>
</div>
<div id="mitte">
<p>
Hier sehen Sie f&uuml;r einen Tag eine &Uuml;bersicht pro Stunde. Angezeigt werden durchschnittliche CPU, maximaler Memory und Anzahl Intervalle. 
Die Stunde ist anklickbar und f&uuml;hrt zur Minutenweisen &Uuml;bersicht. Im Formular kann eine Anzahl Tage angegeben werden, die man zur&uuml;ck m&ouml;chte.
</p>
</div>
<div id="meldung">
 <a href="impressum.jsp">Impressum</a>
</div>
</body>
</html>
