/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pl.polsl311375.controller;

import pl.polsl311375.model.MessageModel;
import pl.polsl311375.view.ConsoleView;
/**
 *
 * @author jakub
 */
public class AppController {
    
    private final MessageModel model;
    private final ConsoleView view;
    
    public AppController(MessageModel model, ConsoleView view) {
        this.model = model;
        this.view = view;
    }
    
    public void run(String[] args) {
    if(args.length >0) {
        model.setName(args[0]);
    } else {
        String name = view.askForName();
        model.setName(name);
    }
    
    view.showMessage("Witaj " + model.getName() + "!");
    
    }
}
