<!doctype html>
<html lang="de">
<head>
<%@ page import="common.*,java.util.*" %>
<%@ page pageEncoding="UTF-8"%>
<meta http-equiv="content-type" content="text/html; charset=UTF-8">
<link href="tageswertesummiert.css" rel="stylesheet" type="text/css" />
</head>
<%
 ArrayList<SatzTageswerte> saetze = (ArrayList<SatzTageswerte>) session.getAttribute("tageswertebefehl");
%>
<body>
<div id="kopf" class="center">
<h1>OnTopWeb # <% out.println(Version.getVersion()); %></h1>
<h3>Tageswerte Befehl</h3>
</div>
<div id="logo">
 <img src="MyOggRadio.png" width="184" height="86"/>
</div>
<div id="mitte">
<table>
<%
 out.println("<tr><th>Zeit</th><th>SUM(CPU)</th><th>Anzahl</th><th>Benutzer</th></tr>");
 for (int i=0;i<saetze.size();i++)
 {
  out.println("<tr>");
  SatzTageswerte satz = saetze.get(i);
  Date zeit = satz.getZeit();
  String benutzer = satz.getBenutzer();
  out.println("<td>" + zeit + "</td>");
  double cpu = satz.getCpu();
  out.println("<td>" + Util.round(cpu) + "</td>");
  int anzahl = satz.getAnzahl();
  out.println("<td>" + anzahl + "</td>");
  out.println("<td>" + benutzer + "</td>");
  out.println("</tr><tr>");
  String befehl = satz.getBefehl();
  out.println("<td colspan=4>" + befehl + "</td>");
  out.println("</tr>");
 }
%>
</table>
</div>
<div id="meldung">
 <a href="impressum.jsp">Impressum</a>#<a href="tageswertebefehl_hilfe.jsp">Hilfe</a>
</div>
</body>
</html>
