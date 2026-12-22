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
<h1>OnTopWeb # <% out.println(Version.getVersion()); %></h1>
<h3>Hilfe</h3>
</div>
<div id="logo">
 <img src="MyOggRadio.png" width="184" height="86"/>
</div>
<div id="mitte">
<p>
OnTop besteht aus drei Komponenten.
</p>
<p>
(1) Einem Java Batch, der als Linux Service permanent l&auml;uft und Daten sammelt. Diese werden in eine Postgresql Datenbank geschrieben.
</p>
<p>
(2) Ein Tomcat Filter, im Tomcat Daten sammelt und direkt in die Datenbank schreibt.
</p>
<p>
(3) Dieser Webanwendung, die Daten anzeigt. Es gibt hier sechs Einstiegspunkte sowie Verwaltung und Tomcat Monitoring<br/>
(a) CPU Heute grafisch<br/>
Eine Grafk, die den CPU Verbrauch im Laufe des Tages zeigt.<br/>
(b) Sammeln summiert (Heute)<br/>
 Durch klicken auf diesen Link sieht man die Werte vom heutigen Tag. Man kann eine Anzahl von Tagen angeben, die man zur&uuml;ck gehen will. Angezeigt werden folgende Werte (in dieser Reihenfolge): 
 durchschnittliche cpu Nutzung in Prozent einer CPU pro gesammeltem Interval, durchschnittliche Memory Nutzung pro gesammeltem Intervall, Anzahl gesammelter Intervalle, ausf&uuml;hrendert Benutzer und in der folge Zeile ausgef&uuml;hrter Befehl.
 Der Befehl kann &uuml;ber 200 Zeichen haben. Das Feld Benutzer ist anklickbar. Es wird eine stundenweise Zusammenfassung angezeigt, in der erneut auf Benutzer geklickt werden kann. 
 Dann werden f&uuml;r den Benutzer alle Intervalle in dieser Stunde angezeigt, in denen er den minimalen CPU Verbrauch &uuml;berschritten hat.
 Angezeigt werden die Felder: Uhrzeit, CPU, Memory, Anzahl (immer 1), Benutzer und in der Folgezeile der Befehl.<br/>
(c) Tageswerte summiert<br/>
Zeigt &uuml;ber alle Tage aufsummiert, den Verbrauch an. Die Felder durchschnittliche CPU, Anzahl und Benutzer werden angezeigt. Das Feld Benutzer ist anklickbar. Es wird dann nach Befehl aufgeschl&uuml;sselt.<br/>
Auch Anzahl ist anklickbar.<br/>
(d) Sammeln stundenweise (Heute)<br/>
Hier wird die CPU Last nach Zeit aufgeschl&uuml;sselt. Es werden nur Intervlle angezeigt, in denen von mindestens einer Task die minimalen CPU Wert &uuml;berschritten wurden.<br/>
(e) Memory Top 10 (Heute)<br/>
Da gibt es nicht viel zu sagen. Es werden die zehn gr&ouml;&szlig;ten Memory Verbraucher am Tag angezeigt.<br/>
(f) CPU Top 10 (Heute)<br/>
 Auch hier: Es werden die zehn gr&ouml;&szlig;ten CPU Verbraucher am Tag angezeigt.<br/>
</p>
<p>
In der Verwaltung k&ouml;nnen alte S&auml;tze gel&ouml;scht werden oder Tageswerte aktualisiert werden. Letzteres geschieht einmal am Tag durch die Sammel Task.
</p>
<p>
Tomcat Monitoring zeigt das Datum (Stunde am Heutigen Tag), sowie die Summe der Dauer in Millisekunden an und die Anzahl der Aufruf f&uuml;r einen Context Pfad an. Bitte beachte, das nur Aufruf angezeigt werden, die eine einstellbare Mindestdauer &uuml;berschreiten.
Desweiteren werden keine CPU oder Memory Resourcen zugeordnet. &Uuml;ber das Datum (Stunde) kann man zur Minutenweisen &Uuml;bersicht kommen. Durch klicken auf Anzahl werden einem alle Eint&auml;ge f&uuml;r die Stunde angezeigt. Auch Dauer ist anklickbar. Dort wird nach IP-Adresse aufgeschl&uuml;sselt.
In der Minutenweisen &Uuml;bersicht kann man ebenfalls auf Anzahl klicken. Das zeigt einem alle Eintr&auml;ge im Intervall an. In der IP &Uuml;bersicht ist eine IP Adresse anklickbar. Dann werden einem alle Eintr&auml;ge zur IP im Intervall angeziegt.
</p>
<p>
Es ist geplant zu jeder Webseite eine eigene Hilfe anzubieten.
</p>
</div>
<div id="meldung">
 <a href="impressum.jsp">Impressum</a>
</div>
</body>
</html>
