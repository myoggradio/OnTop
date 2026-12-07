#!/bin/bash
ONTOP=/home/christian/git/OnTop/
CLASSPATH=${CLASSPATH}:${ONTOP}/lib/ontop.jar
CLASSPATH=${CLASSPATH}:${ONTOP}/lib/postgresql-42.2.18.jar
cd ${ONTOP}
echo $CLASSPATH
java -cp $CLASSPATH -Xmx1024M -Xms128M myoggradio.ontop.Main ${ONTOP}/start.ini
exit

