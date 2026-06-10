package dev.xlynx.app.service.tournament.format

import dev.xlynx.app.dto.Match
import dev.xlynx.app.dto.Team
import dev.xlynx.app.dto.TeamPair

class SwissSystem {

    fun simulate(teams: List<Team>) {
        require(teams.count() == 16)

        var teamsCopy = teams.toMutableList()

        var gridRound = 1;
        while (true) {
            var teamsToPlay = teamsCopy.filter { it.getWins() < 3 && it.getLooses() < 3 }

            if (teamsToPlay.count() <= 0) {
                break
            }

            val gridItems = teamsToPlay.groupBy { "${it.getWins()} - ${it.getLooses()}" }

            for (gridItem in gridItems) {
                var gridItemTeams = gridItem.value
                gridItemTeams = sortTeamsInRound(gridItemTeams, gridRound)
                val gridPairs = makeTeamPairs(gridItemTeams)
                val gridMatches = gridPairs.map { simulateMatchForPair(it) }
            }
            gridRound++
            1
        }

        val resultGridItems = teamsCopy.groupBy { "${it.getWins()} - ${it.getLooses()}" }
        return

    }

    fun simulateMatchForPair(pair: TeamPair): Match {
        val match = Match(pair)

        if (pair.team1.vrs > pair.team2.vrs) {
            match.setResult(13, 10)
        } else {
            match.setResult(10, 13)
        }

        return match
    }

    fun sortTeamsInRound(teams: List<Team>, round: Int): List<Team> {
        val shuffledTeams = teams.shuffled()
        if (round == 1) {
            return shuffledTeams
        }
        fun opponentsWinLooseDiff(team: Team) =
            team.matches.sumOf { it.getOpponent(team).getWins() - it.getOpponent(team).getLooses() }

        val teamComparator = Comparator<Team> { team1: Team, team2: Team ->
            val team1OpponentsScore = opponentsWinLooseDiff(team1)
            val team2OpponentsScore = opponentsWinLooseDiff(team2)
            if (team1OpponentsScore != team2OpponentsScore) {
                return@Comparator team1OpponentsScore - team2OpponentsScore
            }

            return@Comparator team1.vrs - team2.vrs
        }

        shuffledTeams.sortedWith(teamComparator)

        return shuffledTeams
    }

    fun makeTeamPairs(teams: List<Team>): List<TeamPair> {
        return teams
            .chunked(2)
            .map { TeamPair(it[0], it[1]) }
    }

}