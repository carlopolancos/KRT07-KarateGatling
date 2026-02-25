package performance

import com.intuit.karate.gatling.KarateProtocol
import com.intuit.karate.gatling.PreDef._
import io.gatling.core.Predef._
import io.gatling.core.structure.ScenarioBuilder

import scala.concurrent.duration._
import scala.language.postfixOps

class perfRunner extends Simulation {

    val protocol: KarateProtocol = karateProtocol()

    protocol.nameResolver = (req, ctx) => req.getHeader("karate-name")
    protocol.runner.karateEnv("perf")

    val create: ScenarioBuilder = scenario("My 1st perf scenario").exec(karateFeature("classpath:performance/PerfScenario2.feature"))

    setUp {
        create.inject(rampUsers(10) during (5 seconds)).protocols(protocol)
    }
}