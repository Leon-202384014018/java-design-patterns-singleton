# java-design-patterns-singleton
# Design Pattern POC — Singleton

SCP8 assignment: study one pattern from
[iluwatar/java-design-patterns](https://github.com/iluwatar/java-design-patterns)
and implement it with an own example as a proof of concept.

- Reference: https://github.com/iluwatar/java-design-patterns/tree/master/singleton
- Pattern: **Singleton** (创建型 / creational)
- Own example: `CampusSettings` — the one shared settings object of a campus app.

## What the pattern does

Singleton guarantees that a class has **exactly one instance**, and gives a
single global point to reach it.

In this POC:

- `CampusSettings` has a **private constructor**, so nobody can call `new CampusSettings()`.
- The single instance lives in a static inner class (`Holder`) and is created
  lazily on the first `getInstance()` call.
- `getInstance()` always returns the same object, so a change made through one
  reference is seen through every other reference.

## Files

```
design-pattern-poc/
└── singleton/
    ├── src/
    │   └── poc/singleton/
    │       ├── CampusSettings.java   # the singleton class
    │       └── SingletonDemo.java    # POC that proves only one instance exists
    └── README.md
```

## How to compile and run

```bash
cd design-pattern-poc/singleton
javac -encoding UTF-8 -d out src/poc/singleton/*.java
java -cp out poc.singleton.SingletonDemo
```

Expected output:

```
=== Singleton POC: CampusSettings ===
a            : CampusSettings{school='Shaanxi University of Technology', semester='2026-2027-1', appVersion='1.0'}
b            : CampusSettings{school='Shaanxi University of Technology', semester='2026-2027-1', appVersion='1.0'}
a == b       : true
hash a == b  : true
after a.setSemester("2026-2027-2")
b.getSemester(): 2026-2027-2
Result: only one instance exists - singleton works.
