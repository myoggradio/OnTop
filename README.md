# OnTop
Monitoring Sofware in Java die TOP als Datenquelle nutzt.
Sie besteht aus drei Komponenten.
(1) Ein Java Batch, der als Linux Service läuft, die Daten sammelt und in eine Postgresql Datenbank schreibt.
(2) Java Webanwendung, die die gesammelten Daten visualisiert.
(3) Einem Tomcat Filter, der Daten ueber die Dauer einzelner Tomcat Anwendungen sammelt. Und in die Datenbank schreibt.

Hinweise zur Installation
(0) Allgemeines
Die Anwendung ist zwingend nach /home/christian/git/OnTop zu clonen.
Sollte in einen anderen Ordner gecloned werden, so sind viele Anpassungen vorzunehmen, die hier nicht beschrieben sind.
(A) Voraussetzungen
Es wird Folgendes benötigt:
Java in der Version 25 oder hoeher
Postgresql in Version 16 oder hoeher
Tomcat in der Version 10 oder hoeher
TOP ohne Anpassungen
(B) Postgresql
Als erstes ist der Postgresql Teil zu erledigen.
Es muss eine Datenbank namens ontop angelegt werden.
Die Tabellen aus ontop.ddl sind anzulegen.
Der Datenbank User ontop ist anzulegen, der diese Tabellen lesen und schreiben muss.
(C) Sammel Task
start.ini ist anzupassen.
ppasswort ist das Passwort des Postgresql User.
purl muss auf die Postgresql Datenbank zeigen.
Das bedeutet myoggradio.eu ist durch z.B.: localhost zu ersetzen, wenn Tomcat und Postgresql auf demselben Server laufen.
Alle anderen Parameter brauchen nicht agepasst zu werden.
In top.service und start.sh sind die Pfade zur Software anzupassen.
top.service ist nach /etc/systemd/system/ontop.service zu kopieren.
Mit "systemctl start ontop" ist der Service nach jedem BOOT Vorgang neu zu starten.
Mit "journalctl -u ontop -r" koennen Meldung des Service angezeigt werden.
(D) Webanwendung (TOMCAT)
In ontopweb/WEB-INF/web.xml sind die Context Parameter anzupassen.
Und zwar ppasswort und purl.
Der Order ontopweb ist in das webapps Verzeichnis des TOMCAT Servers zu kopieren.
TOMCAT ist neu zu starten.
(E) Tomcat Filter
Der Postgres JDBC Treiber ist nach /var/lib/tomcat10/lib/ zu kopieren
messfilter.jar ist nach /var/lib/tomcat10/lib/ zu kopieren
web.xml ist in /var/lib/tomcat10/conf/web.xml einzubauen
context.xml ist in /var/lib/tomcat10/conf/context.xml einzubauen
Tomcat ist neu zu starten

In der Webanwendungen ist auf der Startseite eine Hilfe verfuegbar.

