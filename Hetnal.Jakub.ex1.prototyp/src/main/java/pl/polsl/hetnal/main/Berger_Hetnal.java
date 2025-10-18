/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package pl.polsl.hetnal.main;
import pl.polsl.hetnal.model.MessageModel;
import pl.polsl.hetnal.view.ConsoleView;
import pl.polsl.hetnal.controller.AppController;
/**
 *
 * @author jakub
 */
public class Berger_Hetnal {

    public static void main(String[] args) {
        MessageModel model = new MessageModel();
        ConsoleView view = new ConsoleView();
        AppController controller = new AppController(model, view);
        controller.run(args);
    }
}
