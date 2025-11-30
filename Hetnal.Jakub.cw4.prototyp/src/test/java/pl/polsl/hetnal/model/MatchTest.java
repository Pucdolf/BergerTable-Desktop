package pl.polsl.hetnal.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * Unit tests for the Match class.
 * Tests cover:
 * - formatting of match labels (label())
 * - detection of BYE involvement (involvesBye()).
 *
 * @author Jakub Hetnal
 * @version 2.0
 */
class MatchTest {

    /**
     * Verifies correct labels for regular matches (no BYE teams involved).
     *
     * @param homeName      name of the home team
     * @param awayName      name of the away team
     * @param expectedLabel expected string returned by label()
     */
    @ParameterizedTest(name = "[{index}] \"{0}\" vs \"{1}\" → label() = \"{2}\"")
    @CsvSource({
            "Team A, Team B, Team A - Team B",
            "Real, Barca, Real - Barca",
            "X, Y, X - Y"
    })
    @DisplayName("label(): formats regular matches correctly")
    void labelForRegularMatches(String homeName, String awayName, String expectedLabel) {
        Team home = new Team(1, homeName);
        Team away = new Team(2, awayName);

        Match match = new Match(home, away, MatchType.REGULAR);

        assertEquals(
                expectedLabel,
                match.label(),
                "label() should format regular matches as \"home - away\"; " +
                        "expected=\"" + expectedLabel + "\", actual=\"" + match.label() + "\""
        );
    }

    /**
     * Verifies correct labels when BYE is involved in a BYE-type match.
     * Cases covered:
     * - BYE vs normal team
     * - normal team vs BYE
     * - BYE vs BYE
     *
     * @param homeName      name of the home team or literal BYE
     * @param awayName      name of the away team or literal BYE
     * @param expectedLabel expected string returned by label()
     */
    @ParameterizedTest(name = "[{index}] home=\"{0}\", away=\"{1}\" → label() = \"{2}\"")
    @CsvSource({
            "BYE, Real, Real - (BYE)",
            "Real, BYE, Real - (BYE)",
            "BYE, BYE, (BYE)"
    })
    @DisplayName("label(): formats matches with BYE correctly")
    void labelForMatchesWithBye(String homeName, String awayName, String expectedLabel) {
        Team home = "BYE".equalsIgnoreCase(homeName)
                ? Team.BYE
                : new Team(1, homeName);

        Team away = "BYE".equalsIgnoreCase(awayName)
                ? Team.BYE
                : new Team(2, awayName);

        Match match = new Match(home, away, MatchType.BYE);

        assertEquals(
                expectedLabel,
                match.label(),
                "label() should format BYE matches correctly; " +
                        "home=\"" + homeName + "\", away=\"" + awayName +
                        "\", expected=\"" + expectedLabel + "\", actual=\"" + match.label() + "\""
        );
    }

    /**
     * Verifies that involvesBye() correctly detects whether
     * at least one of the teams in the match is BYE.
     * Cases covered:
     * - no BYE at all
     * - BYE as home team
     * - BYE as away team
     * - both teams are BYE
     *
     * @param homeName name of the home team or literal BYE
     * @param awayName name of the away team or literal BYE
     * @param expected true if involvesBye() should return true, false otherwise
     */
    @ParameterizedTest(name = "[{index}] home=\"{0}\", away=\"{1}\" → involvesBye() = {2}")
    @CsvSource({
            "Team A, Team B, false",
            "BYE, Team A, true",
            "Team A, BYE, true",
            "BYE, BYE, true"
    })
    @DisplayName("involvesBye(): detects BYE teams correctly")
    void involvesByeDetectsByeTeams(String homeName, String awayName, boolean expected) {
        Team home = "BYE".equalsIgnoreCase(homeName)
                ? Team.BYE
                : new Team(1, homeName);

        Team away = "BYE".equalsIgnoreCase(awayName)
                ? Team.BYE
                : new Team(2, awayName);

        MatchType type = (home.isBye() || away.isBye())
                ? MatchType.BYE
                : MatchType.REGULAR;

        Match match = new Match(home, away, type);

        assertEquals(
                expected,
                match.involvesBye(),
                "involvesBye() returned wrong result for home=\"" + homeName +
                        "\", away=\"" + awayName + "\"; expected=" + expected +
                        ", actual=" + match.involvesBye()
        );
    }
}
