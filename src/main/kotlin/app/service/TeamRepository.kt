package dev.xlynx.app.service

import dev.xlynx.app.dto.Team

class TeamRepository {

    fun getTeams(): List<Team> {
        val list = listOf<Team>(
            Team("Astralis", 1669),
            Team("9z", 1673),
            Team("FUT", 1740),
            Team("Pain", 1531),
            Team("G2", 1695),
            Team("Monte", 1569),
            Team("Spirit", 1999),
            Team("Legacy", 1842),
            Team("GamerLegion", 1674),
            Team("FlyQuest", 1214),
            Team("B8", 1624),
            Team("Tyloo", 1475),
            Team("M80", 1447),
            Team("BIG", 1454),
            Team("BetBoom", 1662),
            Team("MIBR", 1583),
        )

        return list
    }

}