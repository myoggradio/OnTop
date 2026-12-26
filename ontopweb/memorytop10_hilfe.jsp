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
<h1>OnTopWeb # Memoy Top 10 <% out.println(Version.getVersion()); %></h1>
<h3>Hilfe</h3>
</div>
<div id="logo">
 <img src="MyOggRadio.png" width="184" height="86"/>
</div>
<div id="mitte">
<p>
F&uuml;r den heutigen Tag werden die 10 gr&ouml;&szlig;ten Memory Verbraucher angezeigt.
Bitte beachten Sie, das nur Eint&auml;ge f&uuml;r Befehle gemacht werden, die einen mindest CPU Verbrauch haben.
Wenn also ein Befehl zwar sehr viel Memory aber keine CPU verbraucht, wird er hier nicht angezeigt.
Im Formular kann man eine Anzahl Tage angeben, die man in der Zeit zur&uuml;ck m&ouml;chte.
</p>
</div>
<div id="meldung">
 <a href="impressum.jsp">Impressum</a>
</div>
</body>
</html>
