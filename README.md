# Metro Route Planner

A Java-based metro navigation system that finds optimized routes between stations using graph algorithms.

The project models a metro network as a weighted graph and uses BFS and Dijkstra's Algorithm to calculate routes based on different requirements:
- Minimum number of stops
- Minimum travel time

---

## Problem Statement

In a metro network, passengers need to find the best route between two stations.

Different users may have different requirements:
- Finding the route with the fewest stops
- Finding the fastest route based on travel time

This project solves the route planning problem by representing stations and connections using graph data structures.

---

## Features

- Represents metro stations using Graph data structure
- Uses adjacency list representation for efficient storage
- Finds shortest path based on number of stops using BFS
- Finds fastest route based on travel time using Dijkstra's Algorithm
- Reconstructs the complete route from source to destination
- Supports weighted metro connections

---

## Algorithm / Approach

### Graph Representation

The metro network is represented using an adjacency list.

Each station stores its connected stations along with the travel time between them.

Example:

Station A -> Station B (5 minutes)

---

## BFS Approach

BFS is used to find the route with the minimum number of stops.

Steps:

1. Start traversal from the source station.
2. Explore stations level by level using a queue.
3. Store parent information to reconstruct the path.
4. Return the shortest route in terms of stops.

---

## Dijkstra Algorithm Approach

Dijkstra's Algorithm is used to find the route with minimum travel time.

Steps:

1. Initialize all station distances as infinity.
2. Set source station distance as 0.
3. Use a PriorityQueue to process the station with the smallest distance.
4. Relax neighbouring stations and update minimum travel times.
5. Reconstruct the shortest path using parent mapping.

---

## Data Structures Used

- HashMap
  - Stores station and its connected stations

- ArrayList
  - Stores neighbouring stations

- Queue
  - Used in BFS traversal

- PriorityQueue
  - Used as a Min Heap in Dijkstra's Algorithm

- HashSet
  - Tracks visited stations

---

## Complexity Analysis

Let:

V = Number of stations

E = Number of connections


### BFS

Time Complexity:
O(V + E)

Space Complexity:
O(V)


### Dijkstra (Using PriorityQueue)

Time Complexity:
O((V + E) log V)

Space Complexity:
O(V)

----
