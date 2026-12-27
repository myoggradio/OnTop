<!doctype html>
<html lang="de">
<head>
<%@ page import="common.*,java.util.*" %>
<%@ page pageEncoding="UTF-8"%>
<meta http-equiv="content-type" content="text/html; charset=UTF-8">
<link href="tageswertesummiert.css" rel="stylesheet" type="text/css" />
</head>
<%
 ArrayList<SatzTomcatraw> saetze = (ArrayList<SatzTomcatraw>) session.getAttribute("tomcatstundenweise");
 String datum = (String) session.getAttribute("tomcatdatum");
%>
<body>
<div id="kopf" class="center">
<h1>OnTopWeb # <% out.println(Version.getVersion()); %></h1>
<h3>Tomcat Stundenweise</h3>
</div>
<div id="logo">
 <img src="MyOggRadio.png" width="184" height="86"/>
</div>
<div id="mitte">
<form action="tomcatstundenweise.do">
    <label for="datum">Datum JJJJ-MM-TT</label> 
    <input type="text" name="datum" id="datum" maxlength="10" value="<% out.println(datum); %>">
    <button type="submit">Senden</button>
</form>
<table>
<%
 out.println("<tr><th>Datum(Stunde)</th><th>SUM(Dauer)</th><th>SUM(CPU)</th><th>Anzahl</th><th></th></tr>");
 for (int i=0;i<saetze.size();i++)
 {
  out.println("<tr>");
  SatzTomcatraw satz = saetze.get(i);
  String datu = satz.getDatum();
  out.println("<td><a href=\"tomcatminutenweise.do?stunde=" + datu + "&datum=" + datum + "\">" + datu + "</a></td>");
  int dauer = satz.getDauer();
  out.println("<td><a href=\"tomcatip.do?stunde=" + datu + "&datum=" + datum + "\">" + dauer + "</a></td>");
  int cpu = satz.getCpu();
  out.println("<td>" + cpu + "</td>");
  int anzahl = satz.getAnzahl();
  out.println("<td><a href=\"tomcatinterval.do?stunde=" + datu + "&datum=" + datum + "\">" + anzahl + "</a></td>");
  out.println("</tr>");
 }
%>
</table>
</div>
<div id="meldung">
 <a href="impressum.jsp">Impressum</a>#<a href="tomcatstundenweisegrafik.jsp">Grafik</a>#<a href="tomcatstundenweise_hilfe.jsp">Hilfe</a>
</div>
</body>
</html>
