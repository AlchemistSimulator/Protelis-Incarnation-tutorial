import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.collections.beEmpty
import io.kotest.matchers.file.shouldHaveExtension
import io.kotest.matchers.shouldNot
import it.unibo.alchemist.boundary.LoadAlchemist
import it.unibo.alchemist.core.SimulationState
import it.unibo.alchemist.model.positions.Euclidean2DPosition
import it.unibo.alchemist.model.terminators.AfterTime
import it.unibo.alchemist.model.times.DoubleTime
import java.io.File
import java.util.concurrent.TimeUnit

class RunSimulationTest<T> : StringSpec(
    {
        val listOfSimulationPaths = File(SIMULATION_DIRECTORY).walk().filter { it.isFile }.toList()

        listOfSimulationPaths shouldNot beEmpty()

        "extension of configuration files should be $SIMULATION_EXTENSION" {
            listOfSimulationPaths.forEach{ it.shouldHaveExtension(SIMULATION_EXTENSION) }
        }

        "simulations should terminate with no error" {
            listOfSimulationPaths
                .asSequence()
                .map { LoadAlchemist.from(it).getDefault<T, Euclidean2DPosition>() }
                .onEach {
                    it.environment.addTerminator(AfterTime(DoubleTime(SIMULATION_TIME)))
                    it.play()
                    it.run()
                }
                .forEach {
                    it.waitFor(SimulationState.TERMINATED, 0, TimeUnit.MILLISECONDS)
                    assert(it.error.isNone()) {
                        "Error in simulation of: ${it.error.getOrNull()?.message.orEmpty()}"
                    }
                }
        }
    }
) {
    companion object {
        const val SIMULATION_DIRECTORY = "src/main/yaml"
        const val SIMULATION_EXTENSION = ".yml"
        const val SIMULATION_TIME : Double = 10.0
    }
}
