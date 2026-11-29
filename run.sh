#!/bin/bash
if [ $# -eq 0 ]; then   
    echo "No arguments"
    exit 1
fi

if [ ! -f "$1" ]; then
    echo "File does not exist"
    exit 1
fi
rm -f TRADES_REPORT.txt
javac src/*.java

if [ $? -ne 0 ]; then 
    echo "Code did not compile"
    exit 1
fi


java -cp src Main "$1"
mkdir -p reports

if
[ ! -f TRADES_REPORT.txt ]; then
    echo "Report not generated"
    exit 1
fi

DATE=$(date +%Y-%m-%d_%H-%M-%S)
cp TRADES_REPORT.txt reports/report_$DATE.txt
echo "Report saved as report_$DATE"
exit 0

