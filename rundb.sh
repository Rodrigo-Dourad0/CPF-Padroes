#!/bin/sh
cd "$(dirname "$0")" || exit 1
mkdir -p db
java -cp lib/hsqldb.jar org.hsqldb.Server -props server.properties
