# OnTop
Monitoring Sofware in Java die TOP als Datenquelle nutzt.
Sie besteht aus zwei Komponenten.
(1) Ein Java Batch, der als Linux Service läuft, die Daten sammelt und in eine Postgresql Datenbank schreibt.
(2) Java Webanwendung, die die gesammelten Daten visualisiert.
