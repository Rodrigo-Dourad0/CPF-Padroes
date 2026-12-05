#!/bin/sh
cd "$(dirname "$0")" || exit 1
java -cp lib/hsqldb.jar org.hsqldb.util.DatabaseManagerSwing
