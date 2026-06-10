package dev.xlynx.app.service

import dev.xlynx.app.dto.Team
import dev.xlynx.app.service.tournament.format.SwissSystem

class Simulator {

    fun simulate(teams: List<Team>, system: SwissSystem, count: Int = 1): Unit {
        for (i in 0 until count) {
            system.simulate(teams)
        }

    }

}