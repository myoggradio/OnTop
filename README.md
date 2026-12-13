# OnTop
Monitoring Sofware in Java die TOP als Datenquelle nutzt.
Sie besteht aus zwei Komponenten.
(1) Ein Java Batch, der als Linux Service läuft, die Daten sammelt und in eine Postgresql Datenbank schreibt.
(2) Java Webanwendung, die die gesammelten Daten visualisiert.

Hinweise zur Installation
(A) Voraussetzungen
Es wird Folgendes benötigt:
Java in der Version 25 oder hoeher
Postgresql in Version 16 oder hoeher
TOP ohne Anpassungen
(B) Postgresql
Als erstes ist der Postgresql Teil zu erledigen.
Es muss eine Datenbank namens ontop angelegt werden.
Die Tabellen aus ontop.ddl sind anzulegen
Ein Datenbank User ist anzulegen, der diese Tabellen lesen und schreiben muss.
(C) Sammel Task
start.ini ist anzupassen.
top.service ist nach /etc/systemd/system/ontop.service zu kopieren.
Mit "systemctl start ontop" ist der Service nach jedem BOOT Vorgang neu zu starten.
(D) Webanwendung (TOMCAT)
In ontopweb/WEB-INF/web.xml sind die Context Parameter anzupassen.
Der Order ontopweb ist in das webapps Verzeichnis des TOMCAT Servers zu kopieren.
TOMCAT ist neu zu starten.

