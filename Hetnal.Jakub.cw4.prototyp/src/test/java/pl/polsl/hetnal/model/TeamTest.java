package pl.polsl.hetnal.model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.stream.Stream;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;

/**
 * Unit tests for the Team class.
 * Tests cover recognition of BYE teams and validation of input data.
 *
 * @author Jakub Hetnal
 * @version 2.0
 */
class TeamTest {

    /**
     * Verifies that different representations of "BYE" are recognized as a bye team.
     *
     * @param id   team identifier
     * @param name team name
     */
    @ParameterizedTest(name = "[{index}] id={0}, name=\"{1}\" → isBye() = true")
    @MethodSource("byeTeamsProvider")
    @DisplayName("isBye() returns true for BYE teams")
    void isByeReturnsTrueForByeTeams(int id, String name) {
        Team team = new Team(id, name);

        assertTrue(
                team.isBye(),
                "Team with id=" + id + " and name=\"" + name + "\" should be recognized as BYE"
        );
    }

    /**
     * Provides BYE-team arguments for isBye() tests.
     *
     * @return stream of arguments representing BYE teams
     */
    private static Stream<Arguments> byeTeamsProvider() {
        return Stream.of(
                Arguments.of(-1, "BYE"),
                Arguments.of(-1, "bye"),
                Arguments.of(-1, "Bye")
        );
    }

    /**
     * Verifies that regular teams are not treated as BYE.
     *
     * @param id   team identifier
     * @param name team name
     */
    @ParameterizedTest(name = "[{index}] id={0}, name=\"{1}\" → isBye() = false")
    @CsvSource({
            "1, Team A",
            "2, FC Something",
            "3, Real Madrid"
    })
    @DisplayName("isBye() returns false for normal teams")
    void isByeReturnsFalseForNormalTeams(int id, String name) {
        Team team = new Team(id, name);

        assertFalse(
                team.isBye(),
                "Team with id=" + id + " and name=\"" + name + "\" should NOT be recognized as BYE"
        );
    }
}
