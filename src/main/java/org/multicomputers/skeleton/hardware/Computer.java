package org.multicomputers.skeleton.hardware;

import java.util.ArrayList;
import java.util.List;

public class Computer {
    public CPU CPU;
    public GPU GPU;
    public List<HDD> HDDs;
    public int RAM;

    public Computer(CPU CPU, GPU GPU, int RAM, List<HDD> HDDs) {
        this.CPU = CPU;
        this.GPU = GPU;
        this.HDDs = HDDs;
        this.RAM = RAM;
    }
}
