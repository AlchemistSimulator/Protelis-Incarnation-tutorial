# Alchemist tutorial with Protelis

[![CI](https://github.com/AlchemistSimulator/Protelis-Incarnation-tutorial/actions/workflows/build-and-deploy.yml/badge.svg?branch=master)](https://github.com/AlchemistSimulator/Protelis-Incarnation-tutorial/actions/workflows/build-and-deploy.yml)

A series of exercises of increasing complexity on using [Protelis], an aggregate programming language,
inside the [Alchemist] simulator.
It starts from an empty world and ends with a network of devices computing their distance from a source.

The tutorial covers how to write simulations. It does not teach the Protelis language itself.

## Quick start

You need Git, an Internet connection, and Java 8 or later to launch [Gradle].
Any recent release will do: if you have none, get the latest LTS from [Adoptium].
Gradle downloads everything else, including the Java versions needed to build and run the simulations.

```bash
git clone https://github.com/AlchemistSimulator/Protelis-Incarnation-tutorial.git
cd Protelis-Incarnation-tutorial
./gradlew run01-nodes
```

On Windows, use `gradlew.bat` in place of `./gradlew`.

The first launch is slow, because of the downloads.
When the window opens, press <kbd>L</kbd> to show the link between the two nodes.
Nothing moves yet: the first simulation with a program to run is `06-program`, which starts when you press <kbd>P</kbd>.

## The exercises

Follow them in order. For each one, open the simulation file, read its comments, launch it, then try changing it.

| Simulation file                                             | Launch with                   | What it introduces                                          |
| ----------------------------------------------------------- | ----------------------------- | ----------------------------------------------------------- |
| [`00-minimal`](src/main/yaml/00-minimal.yml)                | `./gradlew run00-minimal`      | The smallest valid simulation: an empty world               |
| [`01-nodes`](src/main/yaml/01-nodes.yml)                    | `./gradlew run01-nodes`        | Placing nodes, linking them, and using the interface        |
| [`02-manynodes`](src/main/yaml/02-manynodes.yml)            | `./gradlew run02-manynodes`    | Deploying 10000 nodes at random in a circle                 |
| [`03-grid`](src/main/yaml/03-grid.yml)                      | `./gradlew run03-grid`         | Deploying nodes on a regular grid                           |
| [`04-perturb-grid`](src/main/yaml/04-perturb-grid.yml)      | `./gradlew run04-perturb-grid` | Adding randomness to the grid                               |
| [`05-content`](src/main/yaml/05-content.yml)                | `./gradlew run05-content`      | Giving nodes data (sensors), everywhere or in an area       |
| [`06-program`](src/main/yaml/06-program.yml)                | `./gradlew run06-program`      | Running a Protelis program written in the simulation file   |
| [`07-gradient`](src/main/yaml/07-gradient.yml)              | `./gradlew run07-gradient`     | Loading a program from a [Protelis module][distanceTo]      |

`./gradlew runAll` launches all the simulations, and `./gradlew tasks` lists the available tasks.

## Using the graphical interface

| Input                             | When           | Effect                                                         |
| --------------------------------- | -------------- | -------------------------------------------------------------- |
| <kbd>P</kbd>                      | always         | Plays or pauses the simulation                                 |
| <kbd>R</kbd>                      | always         | Toggles real-time mode                                         |
| <kbd>←</kbd>                      | always         | Slows the simulation down (the graphics update more often)     |
| <kbd>→</kbd>                      | always         | Speeds the simulation up (the graphics update less often)      |
| <kbd>L</kbd>                      | always         | Shows or hides the links between nodes                         |
| <kbd>M</kbd>                      | always         | Shows or hides the marker on the node closest to the pointer   |
| Mouse wheel                       | always         | Zooms in and out                                               |
| Left button drag                  | in normal mode | Moves the view                                                 |
| Right button drag                 | in normal mode | Rotates the view                                               |
| Double click                      | marker visible | Shows the contents and program of the marked node              |
| <kbd>S</kbd>                      | always         | Enters or leaves select mode: drag a rectangle to select nodes |
| <kbd>O</kbd>                      | in select mode | Moves the selected nodes: drag them to their new position      |
| <kbd>E</kbd>                      | in select mode | Edits the contents of the selected nodes                       |
| <kbd>C</kbd>                      | in select mode | Clones the selected nodes: click where to put the copies       |
| <kbd>D</kbd>                      | in select mode | Deletes the selected nodes                                     |

## Experimenting

- **Add a simulation:** create a `.yml` file in `src/main/yaml/`. Gradle generates a task named `run` followed by the
  file name: `my-test.yml` is launched by `./gradlew runMy-test`.
- **Change its look:** save the effects from the interface as `effects/<simulation name>.json`,
  and they will be loaded at the next launch.
- **Write a Protelis module:** add a `.pt` file in `src/main/protelis/`, in the folder matching its module name, as in
  [`distanceTo.pt`][distanceTo], then use the module name as `program` in the simulation file.
- **Run without the interface:** add `-Pbatch=true`. The simulation stops after 2 simulated time units.
- **Check that everything works:** `./gradlew test` runs every simulation without the interface.

If Gradle reports a task as `UP-TO-DATE` and no window opens, nothing has changed since the last run.
Add `--rerun` to launch it anyway:

```bash
./gradlew run07-gradient --rerun
```

## Learn more

- [Alchemist website and documentation][Alchemist]
- [Protelis website and documentation][Protelis]
- [Report a problem with this tutorial](https://github.com/AlchemistSimulator/Protelis-Incarnation-tutorial/issues)

[Adoptium]: https://adoptium.net/
[Alchemist]: https://alchemistsimulator.github.io/
[Gradle]: https://gradle.org/
[Protelis]: https://protelis.github.io/
[distanceTo]: src/main/protelis/org/protelis/tutorial/distanceTo.pt
