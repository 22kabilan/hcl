#!/bin/bash
javac MemoryLab.java
echo "--- StackOverflowError depth vs -Xss ---"
for s in 256k 512k 1m 2m 4m; do
  echo -n "-Xss$s : "
  java -Xss$s MemoryLab stack
done
echo "--- OutOfMemoryError with -Xmx64m ---"
java -Xmx64m MemoryLab oom
echo "--- String += vs StringBuilder ---"
java MemoryLab string
echo "--- GC log (-Xlog:gc, -Xmx64m) ---"
java -Xmx64m -Xlog:gc MemoryLab gc
echo "--- Integer cache ---"
java MemoryLab integer
