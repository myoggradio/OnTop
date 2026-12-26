<!doctype html>
<html lang="de">
<head>
<%@ page import="common.*,java.util.*" %>
<%@ page pageEncoding="UTF-8"%>
<meta http-equiv="content-type" content="text/html; charset=UTF-8">
<link href="tageswertesummiert.css" rel="stylesheet" type="text/css" />
</head>
<%
 ArrayList<SatzSammeln> saetze = (ArrayList<SatzSammeln>) session.getAttribute("sammelnbenutzerstundenweise");
%>
<body>
<div id="kopf" class="center">
<h1>OnTopWeb # <% out.println(Version.getVersion()); %></h1>
<h3>Sammeln Benutzer Stundenweise</h3>
</div>
<div id="logo">
 <img src="MyOggRadio.png" width="184" height="86"/>
</div>
<div id="mitte">
<table>
<%
  out.println("<tr><th>CPU</th><th>Anzahl</th><th>Benutzer</th><th>Stunde</th></tr>");
 for (int i=0;i<saetze.size();i++)
 {
  out.println("<tr>");
  SatzSammeln satz = saetze.get(i);
  double cpu = satz.getCpu();
  out.println("<td>" + Util.round(cpu) + "</td>");
  int anzahl = satz.getAnzahl();
  out.println("<td>" + anzahl + "</td>");
  String benutzer = satz.getBenutzer();
  String stunde = satz.getBefehl();
  out.println("<td><a href=\"sammelnbenutzer.do?benutzer=" + benutzer + "&stunde=" + stunde + "\">" + benutzer + "</a></td>");
  out.println("<td>" + Util.format(Integer.parseInt(stunde),2) + "</td>");
  out.println("</tr>");
 }
%>
</table>
</div>
<div id="meldung">
 <a href="impressum.jsp">Impressum</a>#<a href="sammelnbenutzerstundenweisegrafik.jsp">Grafik</a>#<a href="sammelnbenutzerstundenweise_hilfe.jsp">Hilfe</a>
</div>
</body>
</html>
