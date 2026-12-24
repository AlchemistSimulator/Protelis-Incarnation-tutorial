# Graph Report - Protelis-Incarnation-tutorial  (2026-12-24)

## Corpus Check
- Corpus is ~4,888 words - fits in a single context window. You may not need a graph.

## Summary
- 149 nodes · 156 edges · 15 communities (11 shown, 4 thin omitted)
- Extraction: 99% EXTRACTED · 1% INFERRED · 0% AMBIGUOUS · INFERRED: 1 edges (avg confidence: 0.95)
- Token cost: 45,763 input · 0 output

## Community Hubs (Navigation)
- CI Build Workflow
- Node Contents Simulation
- README and Gradle Setup
- Program Simulation
- Simulation Test Suite
- Gradient Deployment Config
- Basic Nodes Simulation
- Many Nodes Simulation
- Grid Simulation
- Perturbed Grid Simulation
- Gradient Simulation Setup
- CI Triggers
- Gradle Wrapper Script
- Renovate Configuration

## God Nodes (most connected - your core abstractions)
1. `Run Alchemist Tasks (one per simulation)` - 11 edges
2. `success` - 5 edges
3. `deployments` - 5 edges
4. `on` - 4 edges
5. `push` - 4 edges
6. `build` - 4 edges
7. `steps` - 4 edges
8. `deployments` - 4 edges
9. `contents` - 4 edges
10. `deployments` - 4 edges

## Surprising Connections (you probably didn't know these)
- `runAll Task` --conceptually_related_to--> `Run Alchemist Tasks (one per simulation)`  [EXTRACTED]
  README.md → README.md  _Bridges community 2 → community 12_

## Import Cycles
- None detected.

## Hyperedges (group relationships)
- **Tutorial Simulations of Increasing Complexity** — src_main_yaml_01_nodes, src_main_yaml_02_manynodes, src_main_yaml_03_grid, src_main_yaml_04_perturb_grid, src_main_yaml_05_content, src_main_yaml_06_program, src_main_yaml_07_gradient [EXTRACTED 1.00]

## Communities (15 total, 4 thin omitted)

### Community 0 - "CI Build Workflow"
Cohesion: 0.09
Nodes (23): runs-on, steps, strategy, concurrency, cancel-in-progress, group, jobs, build (+15 more)

### Community 1 - "Node Contents Simulation"
Cohesion: 0.13
Nodes (14): concentration, in, molecule, deployments, contents, parameters, type, parameters (+6 more)

### Community 2 - "README and Gradle Setup"
Cohesion: 0.22
Nodes (12): Alchemist tutorial with Protelis (README), AdoptOpenJDK, Alchemist Simulator, JSON Effects Files, Gradle, Gradle-Java Compatibility Matrix, Graphic Interface Shortcuts, Java Prerequisite (+4 more)

### Community 3 - "Program Simulation"
Cohesion: 0.14
Nodes (13): deployments, parameters, programs, type, _gradient, program, time-distribution, incarnation (+5 more)

### Community 5 - "Gradient Deployment Config"
Cohesion: 0.17
Nodes (12): concentration, in, molecule, deployments, contents, parameters, programs, type (+4 more)

### Community 6 - "Basic Nodes Simulation"
Cohesion: 0.22
Nodes (8): deployments, parameters, type, _description, incarnation, network-model, parameters, type

### Community 7 - "Many Nodes Simulation"
Cohesion: 0.25
Nodes (7): deployments, parameters, type, incarnation, network-model, parameters, type

### Community 8 - "Grid Simulation"
Cohesion: 0.25
Nodes (7): deployments, parameters, type, incarnation, network-model, parameters, type

### Community 9 - "Perturbed Grid Simulation"
Cohesion: 0.25
Nodes (7): deployments, parameters, type, incarnation, network-model, parameters, type

### Community 10 - "Gradient Simulation Setup"
Cohesion: 0.25
Nodes (7): _gradient, program, time-distribution, incarnation, network-model, parameters, type

### Community 11 - "CI Triggers"
Cohesion: 0.29
Nodes (7): on, pull_request, push, workflow_dispatch, branches-ignore, paths-ignore, tags

## Knowledge Gaps
- **4 isolated node(s):** `github>DanySK/renovate-config`, `Gradle-Java Compatibility Matrix`, `AdoptOpenJDK`, `Select Mode (move and edit nodes)`
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 87 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **4 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Run Alchemist Tasks (one per simulation)` connect `README and Gradle Setup` to `Node Contents Simulation`, `Program Simulation`, `Basic Nodes Simulation`, `Many Nodes Simulation`, `Grid Simulation`, `Perturbed Grid Simulation`, `Gradient Simulation Setup`, `Gradle Wrapper Script`?**
  _High betweenness centrality (0.395) - this node is a cross-community bridge._
- **What connects `github>DanySK/renovate-config`, `Gradle-Java Compatibility Matrix`, `AdoptOpenJDK` to the rest of the system?**
  _4 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `CI Build Workflow` be split into smaller, more focused modules?**
  _Cohesion score 0.08695652173913043 - nodes in this community are weakly interconnected._
- **Why does `deployments` connect `Gradient Deployment Config` to `Gradient Simulation Setup`?**
  _High betweenness centrality (0.093) - this node is a cross-community bridge._
- **Should `Node Contents Simulation` be split into smaller, more focused modules?**
  _Cohesion score 0.13333333333333333 - nodes in this community are weakly interconnected._
- **Why does `Alchemist tutorial with Protelis (README)` connect `README and Gradle Setup` to `Gradle Wrapper Script`?**
  _High betweenness centrality (0.090) - this node is a cross-community bridge._
- **Should `Program Simulation` be split into smaller, more focused modules?**
  _Cohesion score 0.14285714285714285 - nodes in this community are weakly interconnected._