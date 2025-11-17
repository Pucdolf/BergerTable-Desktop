package pl.polsl.hetnal.model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class BergerTableGeneratorTest {

    private final BergerTableGenerator generator = new BergerTableGenerator();
    
    //generate
    @Test
    @DisplayName("For 4 teams generator returns 3 rounds and 2 matches (single round-robin)")
    void generateForFourTeams() throws InvalidInputException {
        List<String> teams = List.of("A", "B", "C", "D");

        List<List<String>> rounds = generator.generate(teams);

        // n = 4 -> n - 1 = 3 rounds
        assertEquals(3, rounds.size());
        
        for (List<String> round : rounds) {
            assertEquals(2, round.size());
            round.forEach(matchLabel -> {
                assertNotNull(matchLabel);
                assertFalse(matchLabel.isBlank());
                assertTrue(matchLabel.contains("-"));
            });
        }
    }

    @Test
    @DisplayName("For odd amount of teams appears Team#BYE ")
    void generateForOddNumberOfTeamsContainsBye() throws InvalidInputException {
        List<String> teams = List.of("A", "B", "C");

        List<List<String>> rounds = generator.generate(teams);

        assertFalse(rounds.isEmpty());

        boolean containsBye = rounds.stream()
                .flatMap(List::stream)
                .anyMatch(label -> label.toUpperCase().contains("BYE"));

        assertTrue(containsBye, "At least one match should contain BYE");
    }

    
    //validate
    @Test
    @DisplayName("Generator rejects list containing less than two teams")
    void rejectsTooFewTeams() {
        assertThrows(InvalidInputException.class,
                () -> generator.generate(List.of("A")));
    }

    @Test
    @DisplayName("Generator rejects null as list of teams")
    void rejectsNullList() {
        assertThrows(InvalidInputException.class,
                () -> generator.generate(null));
    }

    @Test
    @DisplayName("Generator rejects empty names for teams")
    void rejectsBlankTeamNames() {
        List<String> teams = List.of("A", "  ");

        assertThrows(InvalidInputException.class,
                () -> generator.generate(teams));
    }

    @Test
    @DisplayName("Generator rejects duplicated names (case-insensitive)")
    void rejectsDuplicatedTeamNamesCaseInsensitive() {
        List<String> teams = List.of("Real", "real");

        InvalidInputException ex = assertThrows(InvalidInputException.class,
                () -> generator.generate(teams));

        assertTrue(ex.getMessage().toLowerCase().contains("unique"));
    }
}
