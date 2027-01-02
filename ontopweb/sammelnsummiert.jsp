<!doctype html>
<html lang="de">
<head>
<%@ page import="common.*,java.util.*" %>
<%@ page pageEncoding="UTF-8"%>
<meta http-equiv="content-type" content="text/html; charset=UTF-8">
<link href="tageswertesummiert.css" rel="stylesheet" type="text/css" />
</head>
<%
 ArrayList<SatzSammeln> saetze = (ArrayList<SatzSammeln>) session.getAttribute("sammelnsummiert");
 int tageminus = 0;
 Object obj = session.getAttribute("sammelntageminus");
 if (obj != null) tageminus = (int)obj;
 String sammelnsummiertdatum = (String)session.getAttribute("sammelnsummiertdatum");
%>
<body>
<div id="kopf" class="center">
<h1>OnTopWeb # <% out.println(Version.getVersion()); %></h1>
<h3>Sammeln summiert (Heute)</h3>
</div>
<div id="logo">
 <img src="MyOggRadio.png" width="184" height="86"/>
</div>
<div id="mitte">
<form action="sammelnsummiert.do">
    <label for="tage">Heute - </label> 
    <input type="text" name="tage" id="tage" maxlength="4" value="<% out.println("" + tageminus); %>">
    <button type="submit">Senden</button><% out.println(" " + sammelnsummiertdatum); %>
</form>
<table>
<%
 out.println("<tr><th>CPU</th><th>Memory</th><th>Anzahl</th><th>Benutzer</th><th></th></tr>");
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
  String benutzer = satz.getBenutzer();
  out.println("<td><a href=\"sammelnbenutzerstundenweise.do?benutzer=" + benutzer + "\">" + benutzer + "</a></td>");
  out.println("<td></td></tr><tr>");
  String befehl = satz.getBefehl();
  out.println("<td colspan=5>" + befehl + "</td>");
  out.println("</tr>");
 }
%>
</table>
</div>
<div id="meldung">
 <a href="impressum.jsp">Impressum</a>#<a href="sammelnsummiertgrafik.jsp">Grafik</a>#<a href="sammelnsummiert_hilfe.jsp">Hilfe</a>
</div>
</body>
</html>
