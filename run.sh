#!/bin/bash

echo "Compiling..."
javac -d bin src/*.java

if [ $? -eq 0 ]; then
    echo "Compilation successful. Running Assembler..."
    java -cp bin Assembler "$1"
else
    echo "Compilation failed."
fi