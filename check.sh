#!/usr/bin/env bash
# check.sh: builds the pages and runs their browser checks.
cd "$(dirname "$0")"; mkdir -p target
mvn -q -o package > target/build.txt 2>&1 || { grep ERROR target/build.txt | head -20; exit 1; }
bash pages/browser-checks/all.sh
