package org.multicomputers.skeleton.hardware;

import org.multicomputers.ferro.Globals;
import org.multicomputers.ferro.LuaValue;
import org.multicomputers.ferro.Varargs;
import org.multicomputers.ferro.lib.CorePlatform;
import org.multicomputers.ferro.lib.VarArgFunction;
import org.multicomputers.skeleton.Main;

import java.util.ArrayList;
import java.util.List;

public class Computer {
    public CPU CPU;
    public GPU GPU;
    public List<HDD> HDDs;
    public int RAM;
    public String EEPROM;

    boolean running = false;
    private final Globals globals = CorePlatform.standardGlobals();

    public Computer(CPU CPU, GPU GPU, int RAM, List<HDD> HDDs) {
        this.CPU = CPU;
        this.GPU = GPU;
        this.HDDs = HDDs;
        this.RAM = RAM;
    }

    private void setupGlobals() { // temporary?
        globals.set("print", new VarArgFunction() {
            @Override
            public Varargs invoke(Varargs args) {
                StringBuilder text = new StringBuilder();
                for (int i = 1; i <= args.narg(); i++) {
                    if (i > 1) {
                        text.append("\t");
                    }
                    text.append(args.arg(i).tojstring());
                }

                Main.LOGGER.info("Print is: %s".formatted(text.toString()));
                System.out.print(text);
                return LuaValue.NONE;
            }
        });
    }

    public void run() {
        running = true;

        setupGlobals();
        try {
            LuaValue chunk = globals.load(EEPROM);
            chunk.call();
        } catch (Exception e) {
            running = false;
            Main.LOGGER.fatal("eeprom error: %s".formatted(e.getMessage()));
        }
    }

    void stop() {
        running = false;
    }
}
