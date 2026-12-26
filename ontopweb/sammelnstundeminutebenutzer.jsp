<!doctype html>
<html lang="de">
<head>
<%@ page import="common.*,java.util.*,java.sql.*" %>
<%@ page pageEncoding="UTF-8"%>
<meta http-equiv="content-type" content="text/html; charset=UTF-8">
<link href="tageswertesummiert.css" rel="stylesheet" type="text/css" />
</head>
<%
 ArrayList<SatzSammeln> saetze = (ArrayList<SatzSammeln>) session.getAttribute("sammelnstundeminutebenutzer");
%>
<body>
<div id="kopf" class="center">
<h1>OnTopWeb # <% out.println(Version.getVersion()); %></h1>
<h3>Sammeln Stunde Minute Benutzer</h3>
</div>
<div id="logo">
 <img src="MyOggRadio.png" width="184" height="86"/>
</div>
<div id="mitte">
<table>
<%
 out.println("<tr><th>Zeit</th><th>CPU</th><th>Memory</th><th>Anzahl</th><th>Benutzer</th></tr>");
 for (int i=0;i<saetze.size();i++)
 {
  out.println("<tr>");
  SatzSammeln satz = saetze.get(i);
  Timestamp zeit = satz.getZeit();
  out.println("<td>" + zeit + "</td>");
  double cpu = satz.getCpu();
  out.println("<td>" + Util.round(cpu) + "</td>");
  double mem = satz.getMem();
  out.println("<td>" + Util.round(mem) + "</td>");
  int anzahl = satz.getAnzahl();
  out.println("<td>" + anzahl + "</td>");
  String benutzer = satz.getBenutzer();
  out.println("<td>" + benutzer + "</td>");
  String befehl = satz.getBefehl();
  out.println("</tr><tr><td colspan=5>" + befehl + "</a></td>");
  out.println("</tr>");
 }
%>
</table>
</div>
<div id="meldung">
 <a href="impressum.jsp">Impressum</a>#<a href="sammelnstundeminutebenutzer_hilfe.jsp">Hilfe</a>
</div>
</body>
</html>
