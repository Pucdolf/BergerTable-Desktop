/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package pl.polsl.hetnal.view;

import java.util.List;
/**
 *
 * @author User
 */
public interface View {
     

    public void helloMessage(String message);
    
    public void showMessage(String message);
  
    public void showError(String error);
 
    public int askTeamsCount();
  
    public List<String> askTeamNames(int n);

    public void printSchedule(List<List<String>> schedule);
}
