package ru.vsu.cs.tolkacheva_u_a.task1;

import ru.vsu.cs.tolkacheva_u_a.task1.config.BakeryCoreFactory;
import ru.vsu.cs.tolkacheva_u_a.task1.core.BakeryCore;
import ru.vsu.cs.tolkacheva_u_a.task1.ui.ConsoleUI;

public class Main {

    public static void main(String[] args) {
        BakeryCore core = BakeryCoreFactory.create();
        new ConsoleUI(core).start();
    }
}
