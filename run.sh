#!/bin/bash
mkdir -p out
javac -d out model/*.java view/*.java controller/*.java
java -cp out view.MainFrame
