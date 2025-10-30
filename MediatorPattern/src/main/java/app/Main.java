/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import mediator.ProjectManager;
import model.*;

public class Main {
    public static void main(String[] args) {
        ProjectManager pm = new ProjectManager();

        Developer juan = new Developer("Juan", pm);
        Tester ana = new Tester("Ana", pm);
        Tester mario = new Tester("Mario", pm);
        Manager luis = new Manager("Luis", pm);

        // 1) Dev → Tester
        juan.sendToRole("The login module is ready, please test it.", Role.TESTER);

        // 2) Tester → Dev
        ana.sendToRole("Bug found during validation.", Role.DEVELOPER);

        // 3) Manager → All
        luis.sendToAll("Sprint review tomorrow at 9am.");
    }
}
