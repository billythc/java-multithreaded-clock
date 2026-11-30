# Java Multithreaded Clock

Academic Java project developed during Computer Science studies by Williams William Ikpe. Prepared for portfolio publication.

## Requirements

- JDK 21 (compilation verified with this version)
- Terminal with Bash or Zsh

## SimpleClockApp

Console clock demonstrating Java threads and thread priorities.

From the repository root:

```bash
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out ClockApp
```

Stop the running clock with Ctrl+C.

## Verification

Source compilation was checked using JDK 21. No automated test suite is included.
