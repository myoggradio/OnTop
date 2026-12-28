<!doctype html>
<html lang="de">
<head>
<%@ page import="common.*,java.util.*" %>
<%@ page pageEncoding="UTF-8"%>
<meta http-equiv="content-type" content="text/html; charset=UTF-8">
<link href="tageswertesummiert.css" rel="stylesheet" type="text/css" />
</head>
<%
 ArrayList<SatzTomcatraw> saetze = (ArrayList<SatzTomcatraw>) session.getAttribute("tomcatinterval");
 String datum = (String) session.getAttribute("tomcatdatum");
 String stunde = (String) session.getAttribute("stunde");
%>
<body>
<div id="kopf" class="center">
<h1>OnTopWeb # <% out.println(Version.getVersion()); %></h1>
<h3>Tomcat Interval</h3>
</div>
<div id="logo">
 <img src="MyOggRadio.png" width="184" height="86"/>
</div>
<div id="mitte">
<table>
<%
 out.println("<tr><th>Datum</th><th>Dauer</th><th>CPU</th><th>IP-Adresse</th><th>Status Code</th></tr>");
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
  String ip = satz.getIp();
  out.println("<td>" + ip + "</td>");
  Integer status = satz.getStatus();
  out.println("<td>" + status + "</td>");
  String pfad = satz.getPfad();
  out.println("</tr><tr>");
  // out.println("<td colspan=4>" + pfad + "</td>");
  out.println("<td colspan=4>" + "<a href=\"tomcatpfad.do?pfad=" + pfad + "&datum=" + datum + "\">" + pfad + "</a></td>");
  out.println("</tr>");
 }
%>
</table>
</div>
<div id="meldung">
 <a href="impressum.jsp">Impressum</a>#<a href="tomcatinterval_hilfe.jsp">Hilfe</a>
</div>
</body>
</html>
