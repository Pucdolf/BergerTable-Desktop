/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package pl.polsl311375.hetnal;
import pl.polsl311375.model.MessageModel;
import pl.polsl311375.view.ConsoleView;
import pl.polsl311375.controller.AppController;
/**
 *
 * @author jakub
 */
public class Lab1_Berger_Hetnal {

    public static void main(String[] args) {
        MessageModel model = new MessageModel();
        ConsoleView view = new ConsoleView();
        AppController controller = new AppController(model, view);
        controller.run(args);
    }
}
