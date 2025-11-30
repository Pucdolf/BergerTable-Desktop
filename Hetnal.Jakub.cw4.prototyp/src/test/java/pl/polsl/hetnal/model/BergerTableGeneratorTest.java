package pl.polsl.hetnal.model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * Unit tests for the BergerTableGenerator class.
 * Tests cover both public APIs:
 * - generate(List) returning legacy string labels
 * - generateStructured(List) returning structured rounds and matches.
 *
 * The tests verify:
 * - correct behavior for valid input,
 * - validation failures for invalid input,
 * - logical boundary cases such as minimal team count and odd team count.
 *
 * @author Jakub Hetnal
 * @version 2.0
 */
class BergerTableGeneratorTest {

    // -------------------------------------------------------------------------
    // Test data providers
    // -------------------------------------------------------------------------

    /**
     * Provides minimal valid team list with exactly two teams.
     *
     * @return stream containing a single list of two team names
     */
    static Stream<List<String>> twoTeamsProvider() {
        return Stream.of(
                List.of("A", "B")
        );
    }

    /**
     * Provides valid team list with three teams (odd count).
     *
     * @return stream containing a single list of three team names
     */
    static Stream<List<String>> threeTeamsProvider() {
        return Stream.of(
                List.of("A", "B", "C")
        );
    }

    /**
     * Provides several valid team lists:
     * - 2 teams (minimal valid case),
     * - 3 teams (odd count, BYE should appear),
     * - 4 teams (typical even case).
     *
     * @return stream of valid team-name lists
     */
    static Stream<List<String>> validTeamsProvider() {
        return Stream.of(
                List.of("A", "B"),
                List.of("A", "B", "C"),
                List.of("A", "B", "C", "D")
        );
    }

    /**
     * Provides invalid team-name lists:
     * - null list,
     * - empty list,
     * - too few teams,
     * - duplicate names,
     * - blank name,
     * - case-insensitive duplicates.
     *
     * @return stream of invalid team-name lists
     */
    static Stream<List<String>> invalidTeamsProvider() {
        return Stream.of(
                null,
                List.of(),
                List.of("A"),
                List.of("A", "A"),
                List.of("A", "  "),
                List.of("Real", "real")
        );
    }

    // -------------------------------------------------------------------------
    // Tests for generate(List<String>) 
    // -------------------------------------------------------------------------

    /**
     * Verifies that generate(List) produces exactly one round with one match
     * for the minimal valid input consisting of two teams.
     *
     * @param teamNames list of exactly two valid team names
     * @throws InvalidInputException when validation unexpectedly fails
     */
    @ParameterizedTest(name = "[{index}] teams={0}")
    @MethodSource("twoTeamsProvider")
    @DisplayName("generate(): minimal valid case (2 teams) produces 1 round with 1 match")
    void generateWithTwoTeamsProducesSingleRoundAndMatch(List<String> teamNames)
            throws InvalidInputException {

        BergerTableGenerator generator = new BergerTableGenerator();
        List<List<String>> schedule = generator.generate(teamNames);

        assertNotNull(schedule, "Schedule must not be null for valid input");
        assertEquals(
                1,
                schedule.size(),
                "Two teams should result in exactly one round in legacy schedule"
        );
        assertNotNull(schedule.get(0), "First round must not be null");
        assertEquals(
                1,
                schedule.get(0).size(),
                "Single round for two teams must contain exactly one match"
        );
    }

    /**
     * Verifies that generate(List) produces at least one BYE label
     * when the input contains an odd number of teams.
     *
     * @param teamNames list of three valid team names (odd count)
     * @throws InvalidInputException when validation unexpectedly fails
     */
    @ParameterizedTest(name = "[{index}] teams={0}")
    @MethodSource("threeTeamsProvider")
    @DisplayName("generate(): odd number of teams produces at least one BYE label")
    void generateWithOddTeamsProducesBye(List<String> teamNames)
            throws InvalidInputException {

        BergerTableGenerator generator = new BergerTableGenerator();
        List<List<String>> schedule = generator.generate(teamNames);

        boolean containsBye = schedule.stream()
                .flatMap(List::stream)
                .anyMatch(label -> label.toUpperCase().contains("BYE"));

        assertTrue(
                containsBye,
                "Odd number of teams should result in at least one match label containing 'BYE'"
        );
    }

    /**
     * Verifies that for valid team lists every round and every match label
     * in the legacy schedule is non-null and non-blank.
     *
     * @param teamNames list of valid team names
     * @throws InvalidInputException when validation unexpectedly fails
     */
    @ParameterizedTest(name = "[{index}] teams={0}")
    @MethodSource("validTeamsProvider")
    @DisplayName("generate(): rounds and labels are non-null and non-blank")
    void generateProducesNonNullAndNonBlankLabels(List<String> teamNames)
            throws InvalidInputException {

        BergerTableGenerator generator = new BergerTableGenerator();
        List<List<String>> schedule = generator.generate(teamNames);

        assertNotNull(schedule, "Schedule must not be null for valid input");
        assertFalse(schedule.isEmpty(), "Schedule should not be empty for valid input");

        for (List<String> round : schedule) {
            assertNotNull(round, "Round must not be null");
            assertFalse(round.isEmpty(), "Round must contain at least one match");

            for (String label : round) {
                assertNotNull(label, "Match label must not be null");
                assertFalse(label.isBlank(), "Match label must not be blank");
            }
        }
    }

    /**
     * Verifies that match labels produced by generate(List) always contain
     * a dash or the word BYE (in any case).
     *
     * @param teamNames list of valid team names
     * @throws InvalidInputException when validation unexpectedly fails
     */
    @ParameterizedTest(name = "[{index}] teams={0}")
    @MethodSource("validTeamsProvider")
    @DisplayName("generate(): match labels contain '-' or 'BYE'")
    void generateProducesWellFormedMatchLabels(List<String> teamNames)
            throws InvalidInputException {

        BergerTableGenerator generator = new BergerTableGenerator();
        List<List<String>> schedule = generator.generate(teamNames);

        schedule.stream()
                .flatMap(List::stream)
                .forEach(label ->
                        assertTrue(
                                label.contains("-") || label.toUpperCase().contains("BYE"),
                                "Match label should contain '-' or 'BYE', but was: " + label
                        )
                );
    }

    /**
     * Ensures that invalid team lists passed to generate(List)
     * result in InvalidInputException.
     *
     * @param invalidTeamNames invalid team-name list
     */
    @ParameterizedTest(name = "[{index}] invalid teams={0} → InvalidInputException expected")
    @MethodSource("invalidTeamsProvider")
    @DisplayName("generate(): rejects invalid team lists with InvalidInputException")
    void generateWithInvalidTeamsThrowsInvalidInputException(List<String> invalidTeamNames) {
        BergerTableGenerator generator = new BergerTableGenerator();

        assertThrows(
                InvalidInputException.class,
                () -> generator.generate(invalidTeamNames),
                "generate() should throw InvalidInputException for invalid team list: "
                        + invalidTeamNames
        );
    }

    // -------------------------------------------------------------------------
    // Tests for generateStructured(List<String>)
    // -------------------------------------------------------------------------

    /**
     * Verifies that generateStructured(List) produces exactly one round
     * with one match for the minimal valid input consisting of two teams.
     *
     * @param teamNames list of exactly two valid team names
     * @throws InvalidInputException when validation unexpectedly fails
     */
    @ParameterizedTest(name = "[{index}] teams={0}")
    @MethodSource("twoTeamsProvider")
    @DisplayName("generateStructured(): minimal valid case (2 teams) produces 1 round with 1 match")
    void generateStructuredWithTwoTeamsProducesSingleRoundAndMatch(List<String> teamNames)
            throws InvalidInputException {

        BergerTableGenerator generator = new BergerTableGenerator();
        List<Round> rounds = generator.generateStructured(teamNames);

        assertNotNull(rounds, "Structured schedule must not be null");
        assertEquals(
                1,
                rounds.size(),
                "Two teams should result in exactly one round in structured schedule"
        );

        Round firstRound = rounds.get(0);
        assertNotNull(firstRound, "First round must not be null");
        assertNotNull(firstRound.matches(), "Matches list in first round must not be null");
        assertEquals(
                1,
                firstRound.matches().size(),
                "Single round for two teams must contain exactly one match"
        );
    }

    /**
     * Verifies that generateStructured(List) produces at least one match
     * that involves a BYE team when the input contains an odd number of teams.
     *
     * @param teamNames list of three valid team names (odd count)
     * @throws InvalidInputException when validation unexpectedly fails
     */
    @ParameterizedTest(name = "[{index}] teams={0}")
    @MethodSource("threeTeamsProvider")
    @DisplayName("generateStructured(): odd number of teams produces at least one BYE match")
    void generateStructuredWithOddTeamsProducesByeMatch(List<String> teamNames)
            throws InvalidInputException {

        BergerTableGenerator generator = new BergerTableGenerator();
        List<Round> rounds = generator.generateStructured(teamNames);

        boolean hasByeMatch = rounds.stream()
                .flatMap(round -> round.matches().stream())
                .anyMatch(Match::involvesBye);

        assertTrue(
                hasByeMatch,
                "Odd number of teams should result in at least one structured match involving BYE"
        );
    }

    /**
     * Verifies that generateStructured(List) produces the correct number of rounds
     * and matches per round for different valid team counts.
     *
     * @param teamNames list of valid team names
     * @throws InvalidInputException when validation unexpectedly fails
     */
    @ParameterizedTest(name = "[{index}] teams={0}")
    @MethodSource("validTeamsProvider")
    @DisplayName("generateStructured(): produces correct number of rounds and matches per round")
    void generateStructuredProducesCorrectCounts(List<String> teamNames)
            throws InvalidInputException {

        BergerTableGenerator generator = new BergerTableGenerator();
        List<Round> rounds = generator.generateStructured(teamNames);

        int originalTeamCount = teamNames.size();
        int effectiveTeamCount = (originalTeamCount % 2 == 0)
                ? originalTeamCount
                : originalTeamCount + 1;
        int expectedRounds = effectiveTeamCount - 1;
        int expectedMatchesPerRound = effectiveTeamCount / 2;

        assertEquals(
                expectedRounds,
                rounds.size(),
                "Number of rounds should be equal to (effective team count - 1)"
        );

        for (Round round : rounds) {
            assertNotNull(round, "Round must not be null");
            assertNotNull(round.matches(), "Matches list must not be null");
            assertEquals(
                    expectedMatchesPerRound,
                    round.matches().size(),
                    "Each round should contain effectiveTeamCount/2 matches"
            );
        }
    }

    /**
     * Verifies that generateStructured(List) always produces non-null rounds
     * and matches with non-null teams and match types.
     *
     * @param teamNames list of valid team names
     * @throws InvalidInputException when validation unexpectedly fails
     */
    @ParameterizedTest(name = "[{index}] teams={0}")
    @MethodSource("validTeamsProvider")
    @DisplayName("generateStructured(): rounds, matches and fields are non-null")
    void generateStructuredProducesNonNullStructure(List<String> teamNames)
            throws InvalidInputException {

        BergerTableGenerator generator = new BergerTableGenerator();
        List<Round> rounds = generator.generateStructured(teamNames);

        assertNotNull(rounds, "Structured schedule must not be null");
        assertFalse(rounds.isEmpty(), "Structured schedule should not be empty");

        for (Round round : rounds) {
            assertNotNull(round, "Round must not be null");
            assertTrue(round.number() > 0, "Round number must be positive");

            assertNotNull(round.matches(), "Matches list must not be null");
            assertFalse(round.matches().isEmpty(), "Each round must contain at least one match");

            round.matches().forEach(match -> {
                assertNotNull(match, "Match must not be null");
                assertNotNull(match.home(), "Home team must not be null");
                assertNotNull(match.away(), "Away team must not be null");
                assertNotNull(match.type(), "Match type must not be null");
            });
        }
    }

    /**
     * Ensures that invalid team lists passed to generateStructured(List)
     * result in InvalidInputException.
     *
     * @param invalidTeamNames invalid team-name list
     */
    @ParameterizedTest(name = "[{index}] invalid teams={0} → InvalidInputException expected")
    @MethodSource("invalidTeamsProvider")
    @DisplayName("generateStructured(): rejects invalid team lists with InvalidInputException")
    void generateStructuredWithInvalidTeamsThrowsInvalidInputException(List<String> invalidTeamNames) {
        BergerTableGenerator generator = new BergerTableGenerator();

        assertThrows(
                InvalidInputException.class,
                () -> generator.generateStructured(invalidTeamNames),
                "generateStructured() should throw InvalidInputException for invalid team list: "
                        + invalidTeamNames
        );
    }
}
