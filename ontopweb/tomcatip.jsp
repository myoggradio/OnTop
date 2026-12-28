<!doctype html>
<html lang="de">
<head>
<%@ page import="common.*,java.util.*" %>
<%@ page pageEncoding="UTF-8"%>
<meta http-equiv="content-type" content="text/html; charset=UTF-8">
<link href="tageswertesummiert.css" rel="stylesheet" type="text/css" />
</head>
<%
 ArrayList<SatzTomcatraw> saetze = (ArrayList<SatzTomcatraw>) session.getAttribute("tomcatip");
 String datum = (String) session.getAttribute("tomcatdatum");
 String stunde = (String) session.getAttribute("stunde");
%>
<body>
<div id="kopf" class="center">
<h1>OnTopWeb # <% out.println(Version.getVersion()); %></h1>
<h3>Tomcat IP</h3>
</div>
<div id="logo">
 <img src="MyOggRadio.png" width="184" height="86"/>
</div>
<div id="mitte">
<table>
<%
 out.println("<tr><th>Datum</th><th>Dauer</th><th>CPU</th><th>Anzahl</th><th>IP-Adresse</th></tr>");
 for (int i=0;i<saetze.size();i++)
 {
  out.println("<tr>");
  SatzTomcatraw satz = saetze.get(i);
  String datu = satz.getDatum();
  out.println("<td>" + datu + "</td>");
  int dauer = satz.getDauer();
  out.println("<td>" + dauer + "</td>");
  int cpu = satz.getCpu();
  out.println("<td>" + cpu + "</td>");
  int anzahl = satz.getAnzahl();
  out.println("<td>" + anzahl + "</td>");
  String ip = satz.getIp();
  if (ip == null) out.println("<td>" + ip + "</td>");
  else out.println("<td><a href=\"tomcatipdetail.do?datum=" + datu + "&ip=" + ip + "\">" + ip + "</a></td>");
  out.println("</tr>");
 }
%>
</table>
</div>
<div id="meldung">
<%
 String ip = request.getRemoteAddr();
%>
<a href="impressum.jsp">Impressum</a>#<a href="tomcatipgrafik.jsp">Grafik</a>#<a href="tomcatip_hilfe.jsp">Hilfe</a><br/>
Deine IP-Adresse: <% out.println(ip); %> <br/>
</div>
</body>
</html>
