/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package pl.polsl.hetnal.model;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;

/**
 *
 * @author Jakub Hetnal
 */
public class MatchTest {
    
    @Test
    @DisplayName("label() returns proper description for REGULAR match")
    public void labelForRegularMatch(){
        Team home = new Team(1, "A");
        Team away = new Team(2, "B");
        
        Match match = new Match(home, away, MatchType.REGULAR);
        
        assertEquals("A - B", match.label());
        
    }
    
    
    
    @Test
    @DisplayName("label() returns proper description when BYE is home match")
    public void labelForByeIsHomeMatch(){
        Team home = Team.BYE;
        Team away = new Team(1, "REAL");
        
        Match match = new Match(home, away, MatchType.BYE);
        
        assertEquals("REAL - (BYE)", match.label());
    }
    
    
    @Test
    @DisplayName("label() returns proper description when BYE is away match")
    public void labelForByeIsAwayMatch(){
        Team home = new Team(1, "REAL");
        Team away = Team.BYE;
        
        Match match = new Match(home, away, MatchType.BYE);
        
        assertEquals("REAL - (BYE)", match.label());
        
    }
}
