package dev.xlynx.app.dto

class Match (val teamPair: TeamPair) {
    var winner: Team? = null
        private set

    fun setResult(score1: Int, score2: Int) {
        winner = if (score1 > score2) teamPair.team1 else teamPair.team2
        teamPair.team1.addMatch(this)
        teamPair.team2.addMatch(this)
    }

    fun getOpponent(team: Team): Team {
        return when (team) {
            teamPair.team1 -> teamPair.team2
            teamPair.team2 -> teamPair.team1
            else -> throw IllegalArgumentException("Team is not part of this match")
        }
    }
}