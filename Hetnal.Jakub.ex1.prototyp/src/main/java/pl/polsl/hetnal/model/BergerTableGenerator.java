/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pl.polsl.hetnal.model;
import java.util.ArrayList;
import java.util.List;
import java.util.HashSet;

/**
 *
 * @author jakub
 */
public class BergerTableGenerator {
    private String name;
    
    public BergerTableGenerator() {}
    
    public List<List<String>> generate(List<String> teamNames) throws InvalidInputException {
        
        validate(teamNames);
        
        List<List<String>> schedule = new ArrayList<>();
        
        for(int i = 0; i < 5; i ++){
            
            List<String> round = new ArrayList<>();
            
            for(int j = 0; j<2; j++){
                round.add("Mecz " + i + " " + j);
            }
        }
        return schedule;
    }
    
    
    private void validate(List<String> teamNames) throws InvalidInputException{
        if(teamNames == null || teamNames.size() < 2 ){
            throw new InvalidInputException("At least 2 teams are required.");
        }
        
        HashSet<String> seen = new HashSet<>();
        for(String name : teamNames){
            if(name == null || name.isBlank()){
            throw new InvalidInputException("Team name must be non-empty.");
            }
            String key = name.trim().toLowerCase();
            if(!seen.add(key)){
                throw new InvalidInputException("Team names must be unique (case-insensitive). Duplicated: " + name);
            }
        }
        
    }
   
}
