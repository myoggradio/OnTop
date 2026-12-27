<!doctype html>
<html lang="de">
<head>
<%@ page import="common.*,java.util.*" %>
<%@ page pageEncoding="UTF-8"%>
<meta http-equiv="content-type" content="text/html; charset=UTF-8">
<link href="tageswertesummiert.css" rel="stylesheet" type="text/css" />
</head>
<%
 ArrayList<SatzSammeln> saetze = (ArrayList<SatzSammeln>) session.getAttribute("sammelnstundeminute");
%>
<body>
<div id="kopf" class="center">
<h1>OnTopWeb # <% out.println(Version.getVersion()); %></h1>
<h3>Sammeln Stunde Minute</h3>
</div>
<div id="logo">
 <img src="MyOggRadio.png" width="184" height="86"/>
</div>
<div id="mitte">
<table>
<%
  out.println("<tr><th>CPU</th><th>MaxMem</th><th>Anzahl</th><th>Stunde:Minute</th></tr>");
 for (int i=0;i<saetze.size();i++)
 {
  out.println("<tr>");
  SatzSammeln satz = saetze.get(i);
  double cpu = satz.getCpu();
  out.println("<td>" + Util.round(cpu) + "</td>");
  double mem = satz.getMem();
  out.println("<td>" + Util.round(mem) + "</td>");
  int anzahl = satz.getAnzahl();
  out.println("<td>" + anzahl + "</td>");
  String stundeminute = satz.getBefehl();
  out.println("<td><a href=\"sammelnstundeminutebenutzer.do?stundeminute=" + stundeminute + "\">" + stundeminute + "</a></td>");
  out.println("</tr>");
 }
%>
</table>
</div>
<div id="meldung">
 <a href="impressum.jsp">Impressum</a>#<a href="sammelnstundeminutegrafik.jsp">Grafik</a>#<a href="sammelnstundeminute_hilfe.jsp">Hilfe</a>
</div>
</body>
</html>
