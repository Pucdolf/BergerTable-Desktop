package pl.polsl.hetnal.model;

import java.util.stream.Stream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Unit tests for the Team class.
 * Tests cover recognition of BYE teams and validation of input data.
 * 
 * @author Jakub Hetnal
 */
public class TeamTest {
    
    
    //isBye
    @Test
    @DisplayName("BYE is properly recognized by isBye() method")
    public void byeTeamIsRecognized(){
        assertTrue(Team.BYE.isBye());
        Team alsoBYE = new Team(-1, "BYE");
        assertTrue(alsoBYE.isBye());
    }
    
    @Test
    @DisplayName("Normal team is not BYE")
    public void normalTeamIsNotBye(){
        Team notBYE = new Team(1, "Team A");
        assertFalse(notBYE.isBye());
    }
    
    
    /**
     * Verifies that different representations of "BYE" are recognized as a bye team.
     */
    @ParameterizedTest(name = "[{index}] id={0}, name=''{1}'' → isBye() = true")
    @MethodSource("byeTeamsProvider")
    void isByeReturnsTrueForByeTeams(int id, String name) {
        Team team = new Team(id, name);
        assertTrue(team.isBye());
    }

    private static Stream<Arguments> byeTeamsProvider() {
        return Stream.of(
                Arguments.of(-1, "BYE"),
                Arguments.of(-1, "bye"),
                Arguments.of(-1, "Bye")
        );
    }

    /**
     * Verifies that regular teams are not treated as BYE.
     */
    @ParameterizedTest(name = "[{index}] id={0}, name=''{1}'' → isBye() = false")
    @CsvSource({
            "1, Team A",
            "2, FC Something",
            "3, Real Madrid"
    })
    void isByeReturnsFalseForNormalTeams(int id, String name) {
        Team team = new Team(id, name);
        assertFalse(team.isBye());
    }

    /**
     * Ensures that the constructor rejects IDs smaller than -1 (boundary condition).
     */
    @ParameterizedTest(name = "[{index}] invalid id={0} should throw IllegalArgumentException")
    @ValueSource(ints = { -2, -10, -100 })
    void constructorRejectsTooSmallId(int invalidId) {
        assertThrows(IllegalArgumentException.class,
                () -> new Team(invalidId, "Valid name"));
    }

    /**
     * Ensures that the constructor rejects blank or whitespace-only team names.
     */
    @ParameterizedTest(name = "[{index}] invalid name=\"{0}\" should throw IllegalArgumentException")
    @ValueSource(strings = { "", " ", "   " })
    void constructorRejectsBlankName(String invalidName) {
        assertThrows(IllegalArgumentException.class,
                () -> new Team(1, invalidName));
    }

    /**
     * Ensures that the constructor rejects null as a team name.
     */
    @ParameterizedTest(name = "[{index}] null name should throw IllegalArgumentException")
    @NullSource
    void constructorRejectsNullName(String invalidName) {
        assertThrows(IllegalArgumentException.class,
                () -> new Team(1, invalidName));
    }
}
