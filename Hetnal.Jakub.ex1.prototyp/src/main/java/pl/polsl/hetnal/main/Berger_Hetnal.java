/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package pl.polsl.hetnal.main;
import pl.polsl.hetnal.model.BergerTableGenerator;
import pl.polsl.hetnal.view.View;
import pl.polsl.hetnal.view.ConsoleView;
import pl.polsl.hetnal.controller.AppController;
/**
 *
 * @author jakub
 */
public class Berger_Hetnal {

    public static void main(String[] args) {
        BergerTableGenerator model = new BergerTableGenerator();
        View view = new ConsoleView();
        AppController controller = new AppController(model, view);
        controller.run(args);
    }
}
