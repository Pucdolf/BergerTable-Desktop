package pl.polsl.hetnal.model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * Unit tests for the BergerTableGenerator class.
 * Covers correct schedule generation as well as validation-related exceptions.
 *
 * @author Jakub Hetnal
 */
class BergerTableGeneratorTest {

    private final BergerTableGenerator generator = new BergerTableGenerator();

    /**
     * Verifies that valid lists of team names (even or odd count) produce
     * a non-empty and structurally correct schedule.
     *
     * This test covers:
     * - correct cases,
     * - logical boundary (minimum valid number of teams = 2),
     * - behavior for odd team count (BYE should appear).
     */
    @ParameterizedTest(name = "[{index}] teams={0}")
    @MethodSource("validTeamsProvider")
    @DisplayName("Generator creates a valid schedule for correct team lists")
    void generateScheduleForValidTeams(List<String> teamNames) throws InvalidInputException {
        List<List<String>> schedule = generator.generate(teamNames);

        assertNotNull(schedule, "Schedule must not be null");
        assertFalse(schedule.isEmpty(), "Schedule should not be empty");

        // Generic structural checks for each round and each match label
        schedule.forEach(round -> {
            assertNotNull(round, "Round should not be null");
            assertFalse(round.isEmpty(), "Round should not be empty");
            round.forEach(matchLabel -> {
                assertNotNull(matchLabel, "Match label should not be null");
                assertFalse(matchLabel.isBlank(), "Match label should not be blank");
                assertTrue(matchLabel.contains("-") || matchLabel.toUpperCase().contains("BYE"),
                        "Match label should contain '-' or 'BYE'");
            });
        });

        // For odd number of teams there should be at least one BYE
        if (teamNames.size() % 2 != 0) {
            boolean containsBye = schedule.stream()
                    .flatMap(List::stream)
                    .anyMatch(label -> label.toUpperCase().contains("BYE"));

            assertTrue(containsBye, "At least one match should contain BYE for odd number of teams");
        }
    }

    private static Stream<List<String>> validTeamsProvider() {
        return Stream.of(
                List.of("A", "B"),            // Minimum valid team count (boundary)
                List.of("A", "B", "C"),       // Odd number → BYE should appear
                List.of("A", "B", "C", "D")   // Even number > 2
        );
    }

    /**
     * Ensures that invalid inputs result in InvalidInputException:
     * - null list
     * - too few teams
     * - duplicate names
     * - blank names
     */
    @ParameterizedTest(name = "[{index}] invalid teams={0} → InvalidInputException")
    @MethodSource("invalidTeamsProvider")
    @DisplayName("Generator rejects invalid team lists")
    void generateScheduleForInvalidTeams(List<String> invalidTeamNames) {
        assertThrows(InvalidInputException.class,
                () -> generator.generate(invalidTeamNames));
    }

    private static Stream<List<String>> invalidTeamsProvider() {
        return Stream.of(
                null,                 // null list
                List.of("A"),         // too few teams (boundary invalid case)
                List.of("A", "A"),    // duplicate names
                List.of("A", "  "),   // blank name
                List.of("Real", "real") // case-insensitive duplicates (if validated)
        );
    }
}
