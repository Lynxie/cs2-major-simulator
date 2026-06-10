package dev.xlynx.app.dto

data class Team (
    val name: String,
    val vrs: Int,
) {
    var matches = mutableListOf<Match>()
        private set

    fun addMatch(match: Match) {
        matches.add(match)
    }

    fun getWins(): Int {
        return matches.count { it.winner == this }
    }

    fun getLooses(): Int {
        return matches.count { it.winner != this }
    }

}