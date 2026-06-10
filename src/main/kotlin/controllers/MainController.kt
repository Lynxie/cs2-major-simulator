package dev.xlynx.controllers

import dev.xlynx.app.service.Simulator
import dev.xlynx.app.service.TeamRepository
import dev.xlynx.app.service.tournament.format.SwissSystem
import io.ktor.server.response.respondText
import io.ktor.server.routing.RoutingCall

class MainController {

    private val simulator: Simulator = Simulator()
    private val teamRepository: TeamRepository = TeamRepository()

    suspend fun homepage(call: RoutingCall) {
        val teams = teamRepository.getTeams();
        println(teams)
        val system = SwissSystem();

        simulator.simulate(teams, system, 1)

        call.respondText("Hello, World!")
    }

}