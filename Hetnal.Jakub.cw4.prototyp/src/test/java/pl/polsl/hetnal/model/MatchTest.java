package pl.polsl.hetnal.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * Unit tests for the Match class.
 * Focuses on validating the behavior of the label() method.
 *
 * @author Jakub Hetnal
 */
public class MatchTest {

    /**
     * Verifies correct labels for regular matches (no BYE teams involved).
     */
    @ParameterizedTest(name = "[{index}] \"{0}\" vs \"{1}\" → label() = \"{2}\"")
    @CsvSource({
            "Team A, Team B, Team A - Team B",
            "Real, Barca, Real - Barca",
            "X, Y, X - Y"
    })
    @DisplayName("label() formats regular matches correctly")
    void labelForRegularMatches(String homeName, String awayName, String expectedLabel) {
        Team home = new Team(1, homeName);
        Team away = new Team(2, awayName);

        Match match = new Match(home, away, MatchType.REGULAR);

        assertEquals(expectedLabel, match.label());
    }

    /**
     * Verifies correct labels when one of the teams is BYE.
     */
    @ParameterizedTest(name = "[{index}] home=''{0}'', away=''{1}'' → label() = \"{2}\"")
    @CsvSource({
            "BYE, Real, Real - (BYE)",
            "Real, BYE, Real - (BYE)"
    })
    @DisplayName("label() formats matches with BYE correctly")
    void labelForMatchesWithBye(String homeName, String awayName, String expectedLabel) {
        Team home = "BYE".equalsIgnoreCase(homeName)
                ? Team.BYE
                : new Team(1, homeName);

        Team away = "BYE".equalsIgnoreCase(awayName)
                ? Team.BYE
                : new Team(2, awayName);

        Match match = new Match(home, away, MatchType.BYE);

        assertEquals(expectedLabel, match.label());
    }
}
