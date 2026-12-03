package org.multicomputers.skeleton.hardware;

public class Computer {
    public CPU CPU;
    public GPU GPU;
    public int RAM;

    public Computer(CPU CPU, GPU GPU, int RAM) {
        this.CPU = CPU;
        this.GPU = GPU;
        this.RAM = RAM;
    }
}
