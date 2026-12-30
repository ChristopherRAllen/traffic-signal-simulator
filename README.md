# Traffic Signal Simulator

A Java simulation of traffic moving through two connected four-way
intersections with timed traffic lights. Built for SENG 365 (Software Systems
Development) at the University of Victoria, Fall 2026.

## What it does
- Advances the whole road network one clock tick at a time
- Cycles each traffic light through green, yellow and red with configurable timing
- Rejects light settings that would give conflicting directions a green light
- Limits how many cars each road can hold, based on its length
- Reports the traffic on each road and how many cars left the network

## Run it
You need a Java Development Kit (JDK). Gradle is included.

| | Windows | Mac / Linux |
|---|---|---|
| Run the simulation | `.\gradlew.bat run` | `sh gradlew run` |
| Run the tests | `.\gradlew.bat test` | `sh gradlew test` |

## How the code is organized
| Class | Job |
|---|---|
| `TrafficLight` | One light's state and timing |
| `Intersection` | Four lights, and moving cars between connected roads |
| `Road`, `EntryRoad`, `ExitRoad` | Hold cars, add new cars, and let cars leave |
| `Map` | Stores and validates the intersections and roads |
| `Simulation` | Runs the map for a set number of ticks |

## Who did what
This was a team project. I wrote the Java code and tests in this repository.
My teammates contributed to the requirements and design documents, which are not
included here. See [COMMIT_LOG.md](COMMIT_LOG.md) for the project history.

I used ChatGPT to review code, debug and help write tests. I checked its
suggestions before using them and rejected ones that did not fit the design. For
example, I did not let all four lights update independently, because that could
have produced conflicting green lights.

## Current limits
- The included setup has two intersections
- Cars are counted per road, not tracked one by one
- Waiting time is not calculated yet
