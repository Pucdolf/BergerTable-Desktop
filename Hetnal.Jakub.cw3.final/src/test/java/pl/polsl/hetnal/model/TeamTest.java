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
}
