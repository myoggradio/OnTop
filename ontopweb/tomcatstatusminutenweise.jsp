<!doctype html>
<html lang="de">
<head>
<%@ page import="common.*,java.util.*" %>
<%@ page pageEncoding="UTF-8"%>
<meta http-equiv="content-type" content="text/html; charset=UTF-8">
<link href="tageswertesummiert.css" rel="stylesheet" type="text/css" />
</head>
<%
 ArrayList<SatzTomcatraw> saetze = (ArrayList<SatzTomcatraw>) session.getAttribute("tomcatstatusminutenweise");
 String datum = (String) session.getAttribute("tomcatdatum");
 String stunde = (String) session.getAttribute("tomcatstunde");
 int status = (int) session.getAttribute("tomcatstatus");
%>
<body>
<div id="kopf" class="center">
<h1>OnTopWeb # <% out.println(Version.getVersion()); %></h1>
<h3>Tomcat Status <% out.println("" + status ); %> Minutenweise</h3>
<h3><% out.println(datum + "--" + stunde); %></h3>
</div>
<div id="logo">
 <img src="MyOggRadio.png" width="184" height="86"/>
</div>
<div id="mitte">
<table>
<%
 out.println("<tr><th>Datum(Minute)</th><th>SUM(Dauer)</th><th>SUM(CPU)</th><th>Anzahl</th><th></th></tr>");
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
  out.println("<td><a href=\"tomcatstatusminutenweisedetail.do?minute=" + datu + "\">" + anzahl + "</a></td>" );
  out.println("</tr>");
 }
%>
</table>
</div>
<div id="meldung">
 <a href="impressum.jsp">Impressum</a>#<a href="tomcatstatusminutenweisegrafik.jsp">Grafik</a>#<a href="tomcatstatusminutenweise_hilfe.jsp">Hilfe</a>
</div>
</body>
</html>
